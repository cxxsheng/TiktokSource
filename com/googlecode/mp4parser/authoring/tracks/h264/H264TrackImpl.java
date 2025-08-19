package com.googlecode.mp4parser.authoring.tracks.h264;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack;
import com.googlecode.mp4parser.authoring.tracks.h264.SliceHeader;
import com.googlecode.mp4parser.h264.model.HRDParameters;
import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import com.googlecode.mp4parser.h264.model.VUIParameters;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.Mp4Arrays;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class H264TrackImpl extends AbstractH26XTrack {
    public static final Logger LOG = Logger.getLogger(H264TrackImpl.class.getName());
    public PictureParameterSet currentPictureParameterSet;
    public SeqParameterSet currentSeqParameterSet;
    public boolean determineFrameRate;
    public PictureParameterSet firstPictureParameterSet;
    public SeqParameterSet firstSeqParameterSet;
    public int frameNrInGop;
    public int frametick;
    public int height;
    public String lang;
    public int[] pictureOrderCounts;
    public RangeStartMap<Integer, byte[]> pictureParameterRangeMap;
    public Map<Integer, PictureParameterSet> ppsIdToPps;
    public Map<Integer, byte[]> ppsIdToPpsBytes;
    public int prevPicOrderCntLsb;
    public int prevPicOrderCntMsb;
    public SampleDescriptionBox sampleDescriptionBox;
    public List<Sample> samples;
    public SEIMessage seiMessage;
    public RangeStartMap<Integer, byte[]> seqParameterRangeMap;
    public Map<Integer, SeqParameterSet> spsIdToSps;
    public Map<Integer, byte[]> spsIdToSpsBytes;
    public long timescale;
    public int width;

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return "vide";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.samples;
    }

    public class ByteBufferBackedInputStream extends InputStream {
        public final ByteBuffer buf;

        @Override // java.io.InputStream
        public int read() {
            if (!this.buf.hasRemaining()) {
                return -1;
            }
            return this.buf.get() & 255;
        }

        public ByteBufferBackedInputStream(ByteBuffer byteBuffer) {
            this.buf = byteBuffer.duplicate();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.buf.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i2, this.buf.remaining());
            this.buf.get(bArr, i, iMin);
            return iMin;
        }
    }

    private boolean readVariables() {
        int subHeight;
        int subWidth;
        SeqParameterSet seqParameterSet = this.firstSeqParameterSet;
        this.width = (seqParameterSet.pic_width_in_mbs_minus1 + 1) * 16;
        if (seqParameterSet.frame_mbs_only_flag) {
            subHeight = 1;
        } else {
            subHeight = 2;
        }
        this.height = (seqParameterSet.pic_height_in_map_units_minus1 + 1) * 16 * subHeight;
        if (seqParameterSet.frame_cropping_flag) {
            if (!seqParameterSet.residual_color_transform_flag && seqParameterSet.chroma_format_idc.getId() != 0) {
                subWidth = this.firstSeqParameterSet.chroma_format_idc.getSubWidth();
                subHeight *= this.firstSeqParameterSet.chroma_format_idc.getSubHeight();
            } else {
                subWidth = 1;
            }
            int i = this.width;
            SeqParameterSet seqParameterSet2 = this.firstSeqParameterSet;
            this.width = i - (subWidth * (seqParameterSet2.frame_crop_left_offset + seqParameterSet2.frame_crop_right_offset));
            this.height -= subHeight * (seqParameterSet2.frame_crop_top_offset + seqParameterSet2.frame_crop_bottom_offset);
        }
        return true;
    }

    public void calcCtts() {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.pictureOrderCounts.length) {
            int i4 = UserPublishActiveness.INVALID_VALUE;
            int i5 = 0;
            for (int iMax = Math.max(0, i2 - 128); iMax < Math.min(this.pictureOrderCounts.length, i2 + 128); iMax++) {
                int i6 = this.pictureOrderCounts[iMax];
                if (i6 > i && i6 < i4) {
                    i5 = iMax;
                    i4 = i6;
                }
            }
            int[] iArr = this.pictureOrderCounts;
            i = iArr[i5];
            iArr[i5] = i3;
            i2++;
            i3++;
        }
        int i7 = 0;
        while (true) {
            int[] iArr2 = this.pictureOrderCounts;
            if (i7 >= iArr2.length) {
                this.pictureOrderCounts = new int[0];
                return;
            } else {
                this.ctts.add(new CompositionTimeToSample.Entry(1, iArr2[i7] - i7));
                i7++;
            }
        }
    }

    public class SEIMessage {
        public boolean clock_timestamp_flag;
        public int cnt_dropped_flag;
        public int counting_type;
        public int cpb_removal_delay;
        public int ct_type;
        public int discontinuity_flag;
        public int dpb_removal_delay;
        public int full_timestamp_flag;
        public int hours_value;
        public int minutes_value;
        public int n_frames;
        public int nuit_field_based_flag;
        public int payloadSize;
        public int payloadType;
        public int pic_struct;
        public boolean removal_delay_flag;
        public int seconds_value;
        public SeqParameterSet sps;
        public int time_offset;
        public int time_offset_length;

        public String toString() {
            String str = "SEIMessage{payloadType=" + this.payloadType + ", payloadSize=" + this.payloadSize;
            if (this.payloadType == 1) {
                VUIParameters vUIParameters = this.sps.vuiParams;
                if (vUIParameters.nalHRDParams != null || vUIParameters.vclHRDParams != null) {
                    str = String.valueOf(str) + ", cpb_removal_delay=" + this.cpb_removal_delay + ", dpb_removal_delay=" + this.dpb_removal_delay;
                }
                if (this.sps.vuiParams.pic_struct_present_flag) {
                    str = String.valueOf(str) + ", pic_struct=" + this.pic_struct;
                    if (this.clock_timestamp_flag) {
                        str = String.valueOf(str) + ", ct_type=" + this.ct_type + ", nuit_field_based_flag=" + this.nuit_field_based_flag + ", counting_type=" + this.counting_type + ", full_timestamp_flag=" + this.full_timestamp_flag + ", discontinuity_flag=" + this.discontinuity_flag + ", cnt_dropped_flag=" + this.cnt_dropped_flag + ", n_frames=" + this.n_frames + ", seconds_value=" + this.seconds_value + ", minutes_value=" + this.minutes_value + ", hours_value=" + this.hours_value + ", time_offset_length=" + this.time_offset_length + ", time_offset=" + this.time_offset;
                    }
                }
            }
            return String.valueOf(str).concat("}");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v7, types: [int] */
        /* JADX WARN: Type inference failed for: r2v8, types: [int] */
        public SEIMessage(InputStream inputStream, SeqParameterSet seqParameterSet) throws IOException {
            int i;
            this.sps = seqParameterSet;
            inputStream.read();
            int iAvailable = inputStream.available();
            boolean z = false;
            int i2 = 0;
            while (i2 < iAvailable) {
                this.payloadType = z ? 1 : 0;
                this.payloadSize = z ? 1 : 0;
                int i3 = inputStream.read();
                int i4 = i2 + 1;
                boolean z2 = z;
                while (i3 == 255) {
                    this.payloadType += i3;
                    i3 = inputStream.read();
                    i4++;
                    z2 = false;
                }
                this.payloadType += i3;
                int i5 = inputStream.read();
                i2 = i4 + 1;
                ?? r2 = z2;
                while (i5 == 255) {
                    this.payloadSize += i5;
                    i5 = inputStream.read();
                    i2++;
                    r2 = 0;
                }
                int i6 = this.payloadSize + i5;
                this.payloadSize = i6;
                if (iAvailable - i2 >= i6) {
                    if (this.payloadType == 1) {
                        VUIParameters vUIParameters = seqParameterSet.vuiParams;
                        if (vUIParameters != null && (vUIParameters.nalHRDParams != null || vUIParameters.vclHRDParams != null || vUIParameters.pic_struct_present_flag)) {
                            byte[] bArr = new byte[i6];
                            inputStream.read(bArr);
                            i2 += this.payloadSize;
                            CAVLCReader cAVLCReader = new CAVLCReader(new ByteArrayInputStream(bArr));
                            VUIParameters vUIParameters2 = seqParameterSet.vuiParams;
                            HRDParameters hRDParameters = vUIParameters2.nalHRDParams;
                            if (hRDParameters == null && vUIParameters2.vclHRDParams == null) {
                                this.removal_delay_flag = r2;
                            } else {
                                this.removal_delay_flag = true;
                                this.cpb_removal_delay = cAVLCReader.readU(hRDParameters.cpb_removal_delay_length_minus1 + 1, "SEI: cpb_removal_delay");
                                this.dpb_removal_delay = cAVLCReader.readU(seqParameterSet.vuiParams.nalHRDParams.dpb_output_delay_length_minus1 + 1, "SEI: dpb_removal_delay");
                            }
                            if (seqParameterSet.vuiParams.pic_struct_present_flag) {
                                int u = cAVLCReader.readU(4, "SEI: pic_struct");
                                this.pic_struct = u;
                                switch (u) {
                                    case 3:
                                    case 4:
                                    case 7:
                                        i = 2;
                                        break;
                                    case 5:
                                    case 6:
                                    case 8:
                                        i = 3;
                                        break;
                                    default:
                                        i = 1;
                                        break;
                                }
                                int i7 = 0;
                                do {
                                    boolean bool = cAVLCReader.readBool("pic_timing SEI: clock_timestamp_flag[" + i7 + "]");
                                    this.clock_timestamp_flag = bool;
                                    if (bool) {
                                        this.ct_type = cAVLCReader.readU(2, "pic_timing SEI: ct_type");
                                        this.nuit_field_based_flag = cAVLCReader.readU(1, "pic_timing SEI: nuit_field_based_flag");
                                        this.counting_type = cAVLCReader.readU(5, "pic_timing SEI: counting_type");
                                        this.full_timestamp_flag = cAVLCReader.readU(1, "pic_timing SEI: full_timestamp_flag");
                                        this.discontinuity_flag = cAVLCReader.readU(1, "pic_timing SEI: discontinuity_flag");
                                        this.cnt_dropped_flag = cAVLCReader.readU(1, "pic_timing SEI: cnt_dropped_flag");
                                        this.n_frames = cAVLCReader.readU(8, "pic_timing SEI: n_frames");
                                        if (this.full_timestamp_flag == 1) {
                                            this.seconds_value = cAVLCReader.readU(6, "pic_timing SEI: seconds_value");
                                            this.minutes_value = cAVLCReader.readU(6, "pic_timing SEI: minutes_value");
                                            this.hours_value = cAVLCReader.readU(5, "pic_timing SEI: hours_value");
                                        } else if (cAVLCReader.readBool("pic_timing SEI: seconds_flag")) {
                                            this.seconds_value = cAVLCReader.readU(6, "pic_timing SEI: seconds_value");
                                            if (cAVLCReader.readBool("pic_timing SEI: minutes_flag")) {
                                                this.minutes_value = cAVLCReader.readU(6, "pic_timing SEI: minutes_value");
                                                if (cAVLCReader.readBool("pic_timing SEI: hours_flag")) {
                                                    this.hours_value = cAVLCReader.readU(5, "pic_timing SEI: hours_value");
                                                }
                                            }
                                        }
                                        VUIParameters vUIParameters3 = seqParameterSet.vuiParams;
                                        HRDParameters hRDParameters2 = vUIParameters3.nalHRDParams;
                                        if (hRDParameters2 != null) {
                                            this.time_offset_length = hRDParameters2.time_offset_length;
                                        } else {
                                            HRDParameters hRDParameters3 = vUIParameters3.vclHRDParams;
                                            if (hRDParameters3 != null) {
                                                this.time_offset_length = hRDParameters3.time_offset_length;
                                            } else {
                                                this.time_offset_length = 24;
                                            }
                                        }
                                        this.time_offset = cAVLCReader.readU(24, "pic_timing SEI: time_offset");
                                    }
                                    i7++;
                                } while (i7 < i);
                            }
                        } else {
                            while (r2 < this.payloadSize) {
                                inputStream.read();
                                i2++;
                                r2++;
                            }
                        }
                    } else {
                        for (int i8 = r2; i8 < this.payloadSize; i8++) {
                            inputStream.read();
                            i2++;
                        }
                    }
                } else {
                    i2 = iAvailable;
                }
                H264TrackImpl.LOG.fine(toString());
                z = false;
            }
        }
    }

    private void configureFramerate() {
        if (this.determineFrameRate) {
            VUIParameters vUIParameters = this.firstSeqParameterSet.vuiParams;
            if (vUIParameters != null) {
                long j = vUIParameters.time_scale >> 1;
                this.timescale = j;
                int i = vUIParameters.num_units_in_tick;
                this.frametick = i;
                if (j == 0 || i == 0) {
                    LOG.warning("vuiParams contain invalid values: time_scale: " + this.timescale + " and frame_tick: " + this.frametick + ". Setting frame rate to 25fps");
                    this.timescale = 90000L;
                    this.frametick = 3600;
                }
                if (this.timescale / this.frametick > 100) {
                    LOG.warning("Framerate is " + (this.timescale / this.frametick) + ". That is suspicious.");
                    return;
                }
                return;
            }
            LOG.warning("Can't determine frame rate. Guessing 25 fps");
            this.timescale = 90000L;
            this.frametick = 3600;
        }
    }

    public H264TrackImpl(DataSource dataSource) {
        this(dataSource, "eng");
    }

    public static H264NalUnitHeader getNalUnitHeader(ByteBuffer byteBuffer) {
        H264NalUnitHeader h264NalUnitHeader = new H264NalUnitHeader();
        byte b = byteBuffer.get(0);
        h264NalUnitHeader.nal_ref_idc = (b >> 5) & 3;
        h264NalUnitHeader.nal_unit_type = b & 31;
        return h264NalUnitHeader;
    }

    private void handlePPS(ByteBuffer byteBuffer) {
        ByteBufferBackedInputStream byteBufferBackedInputStream = new ByteBufferBackedInputStream(byteBuffer);
        byteBufferBackedInputStream.read();
        PictureParameterSet pictureParameterSet = PictureParameterSet.read(byteBufferBackedInputStream);
        if (this.firstPictureParameterSet == null) {
            this.firstPictureParameterSet = pictureParameterSet;
        }
        this.currentPictureParameterSet = pictureParameterSet;
        byte[] array = AbstractH26XTrack.toArray((ByteBuffer) byteBuffer.rewind());
        byte[] bArr = this.ppsIdToPpsBytes.get(Integer.valueOf(pictureParameterSet.pic_parameter_set_id));
        if (bArr != null) {
            if (!Arrays.equals(bArr, array)) {
                throw new RuntimeException("OMG - I got two SPS with same ID but different settings! (AVC3 is the solution)");
            }
        } else {
            this.pictureParameterRangeMap.put((RangeStartMap<Integer, byte[]>) Integer.valueOf(this.samples.size()), (Integer) array);
        }
        this.ppsIdToPpsBytes.put(Integer.valueOf(pictureParameterSet.pic_parameter_set_id), array);
        this.ppsIdToPps.put(Integer.valueOf(pictureParameterSet.pic_parameter_set_id), pictureParameterSet);
    }

    private void handleSPS(ByteBuffer byteBuffer) throws IOException {
        InputStream inputStreamCleanBuffer = AbstractH26XTrack.cleanBuffer(new ByteBufferBackedInputStream(byteBuffer));
        inputStreamCleanBuffer.read();
        SeqParameterSet seqParameterSet = SeqParameterSet.read(inputStreamCleanBuffer);
        if (this.firstSeqParameterSet == null) {
            this.firstSeqParameterSet = seqParameterSet;
            configureFramerate();
        }
        this.currentSeqParameterSet = seqParameterSet;
        byte[] array = AbstractH26XTrack.toArray((ByteBuffer) byteBuffer.rewind());
        byte[] bArr = this.spsIdToSpsBytes.get(Integer.valueOf(seqParameterSet.seq_parameter_set_id));
        if (bArr != null) {
            if (Arrays.equals(bArr, array)) {
                this.seqParameterRangeMap.put((RangeStartMap<Integer, byte[]>) Integer.valueOf(this.samples.size()), (Integer) array);
            } else {
                throw new RuntimeException("OMG - I got two SPS with same ID but different settings!");
            }
        }
        this.spsIdToSpsBytes.put(Integer.valueOf(seqParameterSet.seq_parameter_set_id), array);
        this.spsIdToSps.put(Integer.valueOf(seqParameterSet.seq_parameter_set_id), seqParameterSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.googlecode.mp4parser.authoring.tracks.h264.H264TrackImpl$1FirstVclNalDetector] */
    private boolean readSamples(AbstractH26XTrack.LookAhead lookAhead) throws IOException {
        ArrayList arrayList = new ArrayList();
        C1FirstVclNalDetector c1FirstVclNalDetector = 0;
        while (true) {
            ByteBuffer byteBufferFindNextNal = findNextNal(lookAhead);
            if (byteBufferFindNextNal != null) {
                H264NalUnitHeader nalUnitHeader = getNalUnitHeader(byteBufferFindNextNal);
                int i = nalUnitHeader.nal_unit_type;
                switch (i) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        ?? r2 = new Object(byteBufferFindNextNal, nalUnitHeader.nal_ref_idc, i) { // from class: com.googlecode.mp4parser.authoring.tracks.h264.H264TrackImpl.1FirstVclNalDetector
                            public boolean bottom_field_flag;
                            public int delta_pic_order_cnt_0;
                            public int delta_pic_order_cnt_1;
                            public int delta_pic_order_cnt_bottom;
                            public boolean field_pic_flag;
                            public int frame_num;
                            public boolean idrPicFlag;
                            public int idr_pic_id;
                            public int nal_ref_idc;
                            public int pic_order_cnt_lsb;
                            public int pic_order_cnt_type;
                            public int pic_parameter_set_id;

                            public boolean isFirstInNew(C1FirstVclNalDetector c1FirstVclNalDetector2) {
                                boolean z;
                                if (c1FirstVclNalDetector2.frame_num != this.frame_num || c1FirstVclNalDetector2.pic_parameter_set_id != this.pic_parameter_set_id || (z = c1FirstVclNalDetector2.field_pic_flag) != this.field_pic_flag) {
                                    return true;
                                }
                                if ((z && c1FirstVclNalDetector2.bottom_field_flag != this.bottom_field_flag) || c1FirstVclNalDetector2.nal_ref_idc != this.nal_ref_idc) {
                                    return true;
                                }
                                int i2 = c1FirstVclNalDetector2.pic_order_cnt_type;
                                if (i2 == 0) {
                                    if (this.pic_order_cnt_type == 0 && (c1FirstVclNalDetector2.pic_order_cnt_lsb != this.pic_order_cnt_lsb || c1FirstVclNalDetector2.delta_pic_order_cnt_bottom != this.delta_pic_order_cnt_bottom)) {
                                        return true;
                                    }
                                } else if (i2 == 1 && this.pic_order_cnt_type == 1 && (c1FirstVclNalDetector2.delta_pic_order_cnt_0 != this.delta_pic_order_cnt_0 || c1FirstVclNalDetector2.delta_pic_order_cnt_1 != this.delta_pic_order_cnt_1)) {
                                    return true;
                                }
                                boolean z2 = c1FirstVclNalDetector2.idrPicFlag;
                                boolean z3 = this.idrPicFlag;
                                if (z2 != z3) {
                                    return true;
                                }
                                if (z2 && z3 && c1FirstVclNalDetector2.idr_pic_id != this.idr_pic_id) {
                                    return true;
                                }
                                return false;
                            }

                            {
                                boolean z;
                                InputStream inputStreamCleanBuffer = AbstractH26XTrack.cleanBuffer(H264TrackImpl.this.new ByteBufferBackedInputStream(byteBufferFindNextNal));
                                Map<Integer, SeqParameterSet> map = H264TrackImpl.this.spsIdToSps;
                                Map<Integer, PictureParameterSet> map2 = H264TrackImpl.this.ppsIdToPps;
                                if (i == 5) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                SliceHeader sliceHeader = new SliceHeader(inputStreamCleanBuffer, map, map2, z);
                                this.frame_num = sliceHeader.frame_num;
                                int i2 = sliceHeader.pic_parameter_set_id;
                                this.pic_parameter_set_id = i2;
                                this.field_pic_flag = sliceHeader.field_pic_flag;
                                this.bottom_field_flag = sliceHeader.bottom_field_flag;
                                this.nal_ref_idc = i;
                                this.pic_order_cnt_type = H264TrackImpl.this.spsIdToSps.get(Integer.valueOf(H264TrackImpl.this.ppsIdToPps.get(Integer.valueOf(i2)).seq_parameter_set_id)).pic_order_cnt_type;
                                this.delta_pic_order_cnt_bottom = sliceHeader.delta_pic_order_cnt_bottom;
                                this.pic_order_cnt_lsb = sliceHeader.pic_order_cnt_lsb;
                                this.delta_pic_order_cnt_0 = sliceHeader.delta_pic_order_cnt_0;
                                this.delta_pic_order_cnt_1 = sliceHeader.delta_pic_order_cnt_1;
                                this.idr_pic_id = sliceHeader.idr_pic_id;
                            }
                        };
                        if (c1FirstVclNalDetector != 0 && c1FirstVclNalDetector.isFirstInNew(r2)) {
                            LOG.finer("Wrapping up cause of first vcl nal is found");
                            createSample(arrayList);
                        }
                        arrayList.add(byteBufferFindNextNal.rewind());
                        c1FirstVclNalDetector = r2;
                        continue;
                        break;
                    case 6:
                        if (c1FirstVclNalDetector != 0) {
                            LOG.finer("Wrapping up cause of SEI after vcl marks new sample");
                            createSample(arrayList);
                            c1FirstVclNalDetector = 0;
                        }
                        this.seiMessage = new SEIMessage(AbstractH26XTrack.cleanBuffer(new ByteBufferBackedInputStream(byteBufferFindNextNal)), this.currentSeqParameterSet);
                        arrayList.add(byteBufferFindNextNal);
                        continue;
                    case 7:
                        if (c1FirstVclNalDetector != 0) {
                            LOG.finer("Wrapping up cause of SPS after vcl marks new sample");
                            createSample(arrayList);
                            c1FirstVclNalDetector = 0;
                        }
                        handleSPS((ByteBuffer) byteBufferFindNextNal.rewind());
                        continue;
                    case 8:
                        if (c1FirstVclNalDetector != 0) {
                            LOG.finer("Wrapping up cause of PPS after vcl marks new sample");
                            createSample(arrayList);
                            c1FirstVclNalDetector = 0;
                        }
                        handlePPS((ByteBuffer) byteBufferFindNextNal.rewind());
                        continue;
                    case 9:
                        if (c1FirstVclNalDetector != 0) {
                            LOG.finer("Wrapping up cause of AU after vcl marks new sample");
                            createSample(arrayList);
                            c1FirstVclNalDetector = 0;
                        }
                        arrayList.add(byteBufferFindNextNal);
                        continue;
                    case 10:
                    case 11:
                        break;
                    case 12:
                    default:
                        LOG.warning("Unknown NAL unit type: " + nalUnitHeader.nal_unit_type);
                        continue;
                    case 13:
                        throw new RuntimeException("Sequence parameter set extension is not yet handled. Needs TLC.");
                }
            }
        }
        if (arrayList.size() > 0) {
            createSample(arrayList);
        }
        calcCtts();
        long[] jArr = new long[this.samples.size()];
        this.decodingTimes = jArr;
        Arrays.fill(jArr, this.frametick);
        return true;
    }

    private void createSample(List<ByteBuffer> list) {
        int i;
        SampleDependencyTypeBox.Entry entry = new SampleDependencyTypeBox.Entry(0);
        Iterator<ByteBuffer> it = list.iterator();
        H264NalUnitHeader h264NalUnitHeader = null;
        boolean z = false;
        while (it.hasNext()) {
            H264NalUnitHeader nalUnitHeader = getNalUnitHeader(it.next());
            int i2 = nalUnitHeader.nal_unit_type;
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                if (i2 == 5) {
                    z = true;
                }
            }
            h264NalUnitHeader = nalUnitHeader;
        }
        if (h264NalUnitHeader == null) {
            LOG.warning("Sample without Slice");
            return;
        }
        if (z) {
            calcCtts();
        }
        SliceHeader sliceHeader = new SliceHeader(AbstractH26XTrack.cleanBuffer(new ByteBufferBackedInputStream(list.get(list.size() - 1))), this.spsIdToSps, this.ppsIdToPps, z);
        if (h264NalUnitHeader.nal_ref_idc == 0) {
            entry.setSampleIsDependentOn(2);
        } else {
            entry.setSampleIsDependentOn(1);
        }
        SliceHeader.SliceType sliceType = sliceHeader.slice_type;
        if (sliceType != SliceHeader.SliceType.I && sliceType != SliceHeader.SliceType.SI) {
            entry.setSampleDependsOn(1);
        } else {
            entry.setSampleDependsOn(2);
        }
        Sample sampleCreateSampleObject = createSampleObject(list);
        list.clear();
        SEIMessage sEIMessage = this.seiMessage;
        if (sEIMessage == null || sEIMessage.n_frames == 0) {
            this.frameNrInGop = 0;
        }
        SeqParameterSet seqParameterSet = sliceHeader.sps;
        int i3 = seqParameterSet.pic_order_cnt_type;
        if (i3 == 0) {
            int i4 = 1 << (seqParameterSet.log2_max_pic_order_cnt_lsb_minus4 + 4);
            int i5 = sliceHeader.pic_order_cnt_lsb;
            int i6 = this.prevPicOrderCntLsb;
            if (i5 < i6 && i6 - i5 >= i4 / 2) {
                i = this.prevPicOrderCntMsb + i4;
            } else if (i5 > i6 && i5 - i6 > i4 / 2) {
                i = this.prevPicOrderCntMsb - i4;
            } else {
                i = this.prevPicOrderCntMsb;
            }
            this.pictureOrderCounts = Mp4Arrays.copyOfAndAppend(this.pictureOrderCounts, i + i5);
            this.prevPicOrderCntLsb = i5;
            this.prevPicOrderCntMsb = i;
        } else if (i3 != 1) {
            if (i3 == 2) {
                this.pictureOrderCounts = Mp4Arrays.copyOfAndAppend(this.pictureOrderCounts, this.samples.size());
            }
        } else {
            throw new RuntimeException("pic_order_cnt_type == 1 needs to be implemented");
        }
        this.sdtp.add(entry);
        this.frameNrInGop++;
        this.samples.add(sampleCreateSampleObject);
        if (z) {
            this.stss.add(Integer.valueOf(this.samples.size()));
        }
    }

    private void parse(AbstractH26XTrack.LookAhead lookAhead) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        this.samples = new ArrayList();
        if (readSamples(lookAhead)) {
            if (readVariables()) {
                this.sampleDescriptionBox = new SampleDescriptionBox();
                VisualSampleEntry visualSampleEntry = new VisualSampleEntry("avc1");
                visualSampleEntry.setDataReferenceIndex(1);
                visualSampleEntry.setDepth(24);
                visualSampleEntry.setFrameCount(1);
                visualSampleEntry.setHorizresolution(72.0d);
                visualSampleEntry.setVertresolution(72.0d);
                visualSampleEntry.setWidth(this.width);
                visualSampleEntry.setHeight(this.height);
                visualSampleEntry.setCompressorname("AVC Coding");
                AvcConfigurationBox avcConfigurationBox = new AvcConfigurationBox();
                avcConfigurationBox.setSequenceParameterSets(new ArrayList(this.spsIdToSpsBytes.values()));
                avcConfigurationBox.setPictureParameterSets(new ArrayList(this.ppsIdToPpsBytes.values()));
                avcConfigurationBox.setAvcLevelIndication(this.firstSeqParameterSet.level_idc);
                avcConfigurationBox.setAvcProfileIndication(this.firstSeqParameterSet.profile_idc);
                avcConfigurationBox.setBitDepthLumaMinus8(this.firstSeqParameterSet.bit_depth_luma_minus8);
                avcConfigurationBox.setBitDepthChromaMinus8(this.firstSeqParameterSet.bit_depth_chroma_minus8);
                avcConfigurationBox.setChromaFormat(this.firstSeqParameterSet.chroma_format_idc.getId());
                avcConfigurationBox.setConfigurationVersion(1);
                avcConfigurationBox.setLengthSizeMinusOne(3);
                SeqParameterSet seqParameterSet = this.firstSeqParameterSet;
                int i5 = 0;
                if (seqParameterSet.constraint_set_0_flag) {
                    i = 128;
                } else {
                    i = 0;
                }
                if (seqParameterSet.constraint_set_1_flag) {
                    i2 = 64;
                } else {
                    i2 = 0;
                }
                int i6 = i + i2;
                if (seqParameterSet.constraint_set_2_flag) {
                    i3 = 32;
                } else {
                    i3 = 0;
                }
                int i7 = i6 + i3;
                if (seqParameterSet.constraint_set_3_flag) {
                    i4 = 16;
                } else {
                    i4 = 0;
                }
                int i8 = i7 + i4;
                if (seqParameterSet.constraint_set_4_flag) {
                    i5 = 8;
                }
                avcConfigurationBox.setProfileCompatibility(i8 + i5 + ((int) (seqParameterSet.reserved_zero_2bits & 3)));
                visualSampleEntry.addBox(avcConfigurationBox);
                this.sampleDescriptionBox.addBox(visualSampleEntry);
                this.trackMetaData.setCreationTime(new Date());
                this.trackMetaData.setModificationTime(new Date());
                this.trackMetaData.setLanguage(this.lang);
                this.trackMetaData.setTimescale(this.timescale);
                this.trackMetaData.setWidth(this.width);
                this.trackMetaData.setHeight(this.height);
                return;
            }
            throw new IOException();
        }
        throw new IOException();
    }

    public H264TrackImpl(DataSource dataSource, String str) {
        this(dataSource, str, -1L, -1);
    }

    private int calcPOC0(H264NalUnitHeader h264NalUnitHeader, SliceHeader sliceHeader) {
        int i;
        int i2 = sliceHeader.pic_order_cnt_lsb;
        int i3 = 1 << (sliceHeader.sps.log2_max_pic_order_cnt_lsb_minus4 + 4);
        int i4 = this.prevPicOrderCntLsb;
        if (i2 < i4 && i4 - i2 >= i3 / 2) {
            i = this.prevPicOrderCntMsb + i3;
        } else if (i2 > i4 && i2 - i4 > i3 / 2) {
            i = this.prevPicOrderCntMsb - i3;
        } else {
            i = this.prevPicOrderCntMsb;
        }
        if (h264NalUnitHeader.nal_ref_idc != 0) {
            this.prevPicOrderCntMsb = i;
            this.prevPicOrderCntLsb = i2;
        }
        return i + i2;
    }

    private int calcPOC2(int i, H264NalUnitHeader h264NalUnitHeader, SliceHeader sliceHeader) {
        if (h264NalUnitHeader.nal_ref_idc == 0) {
            return (i * 2) - 1;
        }
        return i * 2;
    }

    private int calcPoc(int i, H264NalUnitHeader h264NalUnitHeader, SliceHeader sliceHeader) {
        int i2 = sliceHeader.sps.pic_order_cnt_type;
        if (i2 == 0) {
            return calcPOC0(h264NalUnitHeader, sliceHeader);
        }
        if (i2 == 1) {
            return calcPOC1(i, h264NalUnitHeader, sliceHeader);
        }
        return calcPOC2(i, h264NalUnitHeader, sliceHeader);
    }

    private int calcPOC1(int i, H264NalUnitHeader h264NalUnitHeader, SliceHeader sliceHeader) {
        int i2;
        int i3 = 0;
        if (sliceHeader.sps.num_ref_frames_in_pic_order_cnt_cycle == 0) {
            i = 0;
        }
        if (h264NalUnitHeader.nal_ref_idc == 0 && i > 0) {
            i--;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            SeqParameterSet seqParameterSet = sliceHeader.sps;
            i2 = seqParameterSet.num_ref_frames_in_pic_order_cnt_cycle;
            if (i4 >= i2) {
                break;
            }
            i5 += seqParameterSet.offsetForRefFrame[i4];
            i4++;
        }
        if (i > 0) {
            int i6 = i - 1;
            int i7 = i6 / i2;
            int i8 = i6 % i2;
            int i9 = i7 * i5;
            while (i3 <= i8) {
                i9 += sliceHeader.sps.offsetForRefFrame[i3];
                i3++;
            }
            i3 = i9;
        }
        if (h264NalUnitHeader.nal_ref_idc == 0) {
            i3 += sliceHeader.sps.offset_for_non_ref_pic;
        }
        return i3 + sliceHeader.delta_pic_order_cnt_0;
    }

    public H264TrackImpl(DataSource dataSource, String str, long j, int i) throws IOException {
        super(dataSource);
        this.spsIdToSpsBytes = new HashMap();
        this.spsIdToSps = new HashMap();
        this.ppsIdToPpsBytes = new HashMap();
        this.ppsIdToPps = new HashMap();
        this.firstSeqParameterSet = null;
        this.firstPictureParameterSet = null;
        this.currentSeqParameterSet = null;
        this.currentPictureParameterSet = null;
        this.seqParameterRangeMap = new RangeStartMap<>();
        this.pictureParameterRangeMap = new RangeStartMap<>();
        this.frameNrInGop = 0;
        this.pictureOrderCounts = new int[0];
        this.prevPicOrderCntLsb = 0;
        this.prevPicOrderCntMsb = 0;
        this.determineFrameRate = true;
        this.lang = str;
        this.timescale = j;
        this.frametick = i;
        if (j > 0 && i > 0) {
            this.determineFrameRate = false;
        }
        parse(new AbstractH26XTrack.LookAhead(dataSource));
    }
}
