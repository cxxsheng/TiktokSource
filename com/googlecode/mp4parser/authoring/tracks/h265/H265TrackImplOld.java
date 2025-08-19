package com.googlecode.mp4parser.authoring.tracks.h265;

import androidx.core.view.MotionEventCompat;
import com.coremedia.iso.IsoTypeReader;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord;
import com.vivo.push.BuildConfig;
import com.xiaomi.clientreport.data.Config;
import java.io.EOFException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes41.dex */
public class H265TrackImplOld {
    public LinkedHashMap<Long, ByteBuffer> videoParamterSets = new LinkedHashMap<>();
    public LinkedHashMap<Long, ByteBuffer> sequenceParamterSets = new LinkedHashMap<>();
    public LinkedHashMap<Long, ByteBuffer> pictureParamterSets = new LinkedHashMap<>();
    public List<Long> syncSamples = new ArrayList();
    public List<Sample> samples = new ArrayList();

    public static class NalUnitHeader {
        public int forbiddenZeroFlag;
        public int nalUnitType;
        public int nuhLayerId;
        public int nuhTemporalIdPlusOne;
    }

    public class LookAhead {
        public ByteBuffer buffer;
        public long bufferStartPos;
        public DataSource dataSource;
        public int inBufferPos;
        public long start;

        public void discardByte() {
            this.inBufferPos++;
        }

        public void discardNext3AndMarkStart() {
            int i = this.inBufferPos + 3;
            this.inBufferPos = i;
            this.start = this.bufferStartPos + i;
        }

        public void fillBuffer() {
            DataSource dataSource = this.dataSource;
            this.buffer = dataSource.map(this.bufferStartPos, Math.min(dataSource.size() - this.bufferStartPos, Config.DEFAULT_MAX_FILE_LENGTH));
        }

        public ByteBuffer getNal() {
            long j = this.start;
            long j2 = this.bufferStartPos;
            if (j >= j2) {
                this.buffer.position((int) (j - j2));
                ByteBuffer byteBufferSlice = this.buffer.slice();
                byteBufferSlice.limit((int) (this.inBufferPos - (this.start - this.bufferStartPos)));
                return byteBufferSlice;
            }
            throw new RuntimeException("damn! NAL exceeds buffer");
        }

        public boolean nextThreeEquals000or001orEof() {
            int iLimit = this.buffer.limit();
            int i = this.inBufferPos;
            if (iLimit - i >= 3) {
                if (this.buffer.get(i) != 0 || this.buffer.get(this.inBufferPos + 1) != 0 || (this.buffer.get(this.inBufferPos + 2) != 0 && this.buffer.get(this.inBufferPos + 2) != 1)) {
                    return false;
                }
                return true;
            }
            if (this.bufferStartPos + i + 3 > this.dataSource.size()) {
                if (this.bufferStartPos + this.inBufferPos != this.dataSource.size()) {
                    return false;
                }
                return true;
            }
            this.bufferStartPos = this.start;
            this.inBufferPos = 0;
            fillBuffer();
            return nextThreeEquals000or001orEof();
        }

        public boolean nextThreeEquals001() throws EOFException {
            int iLimit = this.buffer.limit();
            int i = this.inBufferPos;
            if (iLimit - i >= 3) {
                if (this.buffer.get(i) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && this.buffer.get(this.inBufferPos + 2) == 1) {
                    return true;
                }
                return false;
            }
            if (this.bufferStartPos + i == this.dataSource.size()) {
                throw new EOFException();
            }
            throw new RuntimeException("buffer repositioning require");
        }

        public LookAhead(DataSource dataSource) {
            this.dataSource = dataSource;
            fillBuffer();
        }
    }

    /* loaded from: classes8.dex */
    public enum PARSE_STATE {
        AUD_SEI_SLICE,
        SEI_SLICE,
        SLICE_OES_EOB;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static PARSE_STATE[] valuesCustom() {
            PARSE_STATE[] parse_stateArrValuesCustom = values();
            int length = parse_stateArrValuesCustom.length;
            PARSE_STATE[] parse_stateArr = new PARSE_STATE[length];
            System.arraycopy(parse_stateArrValuesCustom, 0, parse_stateArr, 0, length);
            return parse_stateArr;
        }
    }

    private List<HevcDecoderConfigurationRecord.Array> getArrays() {
        HevcDecoderConfigurationRecord.Array array = new HevcDecoderConfigurationRecord.Array();
        array.array_completeness = true;
        array.nal_unit_type = 32;
        array.nalUnits = new ArrayList();
        for (ByteBuffer byteBuffer : this.videoParamterSets.values()) {
            byte[] bArr = new byte[byteBuffer.limit()];
            byteBuffer.position(0);
            byteBuffer.get(bArr);
            array.nalUnits.add(bArr);
        }
        HevcDecoderConfigurationRecord.Array array2 = new HevcDecoderConfigurationRecord.Array();
        array2.array_completeness = true;
        array2.nal_unit_type = 33;
        array2.nalUnits = new ArrayList();
        for (ByteBuffer byteBuffer2 : this.sequenceParamterSets.values()) {
            byte[] bArr2 = new byte[byteBuffer2.limit()];
            byteBuffer2.position(0);
            byteBuffer2.get(bArr2);
            array2.nalUnits.add(bArr2);
        }
        HevcDecoderConfigurationRecord.Array array3 = new HevcDecoderConfigurationRecord.Array();
        array3.array_completeness = true;
        array3.nal_unit_type = 33;
        array3.nalUnits = new ArrayList();
        for (ByteBuffer byteBuffer3 : this.pictureParamterSets.values()) {
            byte[] bArr3 = new byte[byteBuffer3.limit()];
            byteBuffer3.position(0);
            byteBuffer3.get(bArr3);
            array3.nalUnits.add(bArr3);
        }
        return Arrays.asList(array, array2, array3);
    }

    public static void main(String[] strArr) {
        new H265TrackImplOld(new FileDataSourceImpl("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
    }

    private ByteBuffer findNextNal(LookAhead lookAhead) {
        while (!lookAhead.nextThreeEquals001()) {
            try {
                lookAhead.discardByte();
            } catch (EOFException unused) {
                return null;
            }
        }
        lookAhead.discardNext3AndMarkStart();
        while (!lookAhead.nextThreeEquals000or001orEof()) {
            lookAhead.discardByte();
        }
        return lookAhead.getNal();
    }

    public NalUnitHeader getNalUnitHeader(ByteBuffer byteBuffer) {
        byteBuffer.position(0);
        int uInt16 = IsoTypeReader.readUInt16(byteBuffer);
        NalUnitHeader nalUnitHeader = new NalUnitHeader();
        nalUnitHeader.forbiddenZeroFlag = (32768 & uInt16) >> 15;
        nalUnitHeader.nalUnitType = (uInt16 & 32256) >> 9;
        nalUnitHeader.nuhLayerId = (uInt16 & BuildConfig.VERSION_CODE) >> 3;
        nalUnitHeader.nuhTemporalIdPlusOne = uInt16 & 7;
        return nalUnitHeader;
    }

    public Sample createSample(List<ByteBuffer> list) {
        byte[] bArr = new byte[list.size() * 4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Iterator<ByteBuffer> it = list.iterator();
        while (it.hasNext()) {
            byteBufferWrap.putInt(it.next().remaining());
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            int i2 = i * 2;
            byteBufferArr[i2] = ByteBuffer.wrap(bArr, i * 4, 4);
            byteBufferArr[i2 + 1] = list.get(i);
        }
        return new SampleImpl(byteBufferArr);
    }

    public H265TrackImplOld(DataSource dataSource) {
        LookAhead lookAhead = new LookAhead(dataSource);
        ArrayList arrayList = new ArrayList();
        long j = 1;
        int i = 0;
        while (true) {
            ByteBuffer byteBufferFindNextNal = findNextNal(lookAhead);
            if (byteBufferFindNextNal == null) {
                System.err.println("");
                HevcDecoderConfigurationRecord hevcDecoderConfigurationRecord = new HevcDecoderConfigurationRecord();
                hevcDecoderConfigurationRecord.setArrays(getArrays());
                hevcDecoderConfigurationRecord.setAvgFrameRate(0);
                return;
            }
            NalUnitHeader nalUnitHeader = getNalUnitHeader(byteBufferFindNextNal);
            switch (nalUnitHeader.nalUnitType) {
                case 32:
                    this.videoParamterSets.put(Long.valueOf(j), byteBufferFindNextNal);
                    break;
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    this.sequenceParamterSets.put(Long.valueOf(j), byteBufferFindNextNal);
                    break;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    this.pictureParamterSets.put(Long.valueOf(j), byteBufferFindNextNal);
                    break;
            }
            int i2 = nalUnitHeader.nalUnitType;
            i = i2 < 32 ? i2 : i;
            if (isFirstOfAU(i2, byteBufferFindNextNal, arrayList) && !arrayList.isEmpty()) {
                System.err.println("##########################");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ByteBuffer byteBuffer = (ByteBuffer) it.next();
                    NalUnitHeader nalUnitHeader2 = getNalUnitHeader(byteBuffer);
                    System.err.println(String.format("type: %3d - layer: %3d - tempId: %3d - size: %3d", Integer.valueOf(nalUnitHeader2.nalUnitType), Integer.valueOf(nalUnitHeader2.nuhLayerId), Integer.valueOf(nalUnitHeader2.nuhTemporalIdPlusOne), Integer.valueOf(byteBuffer.limit())));
                }
                System.err.println("                          ##########################");
                this.samples.add(createSample(arrayList));
                arrayList.clear();
                j++;
            }
            arrayList.add(byteBufferFindNextNal);
            if (i >= 16 && i <= 21) {
                this.syncSamples.add(Long.valueOf(j));
            }
        }
    }

    public int getFrameRate(ByteBuffer byteBuffer) {
        int i;
        CAVLCReader cAVLCReader = new CAVLCReader(Channels.newInputStream(new ByteBufferByteChannel((ByteBuffer) byteBuffer.position(0))));
        cAVLCReader.readU(4, "vps_parameter_set_id");
        cAVLCReader.readU(2, "vps_reserved_three_2bits");
        cAVLCReader.readU(6, "vps_max_layers_minus1");
        int u = cAVLCReader.readU(3, "vps_max_sub_layers_minus1");
        cAVLCReader.readBool("vps_temporal_id_nesting_flag");
        cAVLCReader.readU(16, "vps_reserved_0xffff_16bits");
        profile_tier_level(u, cAVLCReader);
        if (cAVLCReader.readBool("vps_sub_layer_ordering_info_present_flag")) {
            i = 0;
        } else {
            i = u;
        }
        while (i <= u) {
            cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i + "]");
            cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i + "]");
            cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i + "]");
            i++;
        }
        int u2 = cAVLCReader.readU(6, "vps_max_layer_id");
        int ue = cAVLCReader.readUE("vps_num_layer_sets_minus1");
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, ue, u2);
        for (int i2 = 1; i2 <= ue; i2++) {
            for (int i3 = 0; i3 <= u2; i3++) {
                zArr[i2][i3] = cAVLCReader.readBool("layer_id_included_flag[" + i2 + "][" + i3 + "]");
            }
        }
        if (cAVLCReader.readBool("vps_timing_info_present_flag")) {
            cAVLCReader.readU(32, "vps_num_units_in_tick");
            cAVLCReader.readU(32, "vps_time_scale");
            if (cAVLCReader.readBool("vps_poc_proportional_to_timing_flag")) {
                cAVLCReader.readUE("vps_num_ticks_poc_diff_one_minus1");
            }
            int ue2 = cAVLCReader.readUE("vps_num_hrd_parameters");
            boolean[] zArr2 = new boolean[ue2];
            for (int i4 = 0; i4 < ue2; i4++) {
                cAVLCReader.readUE("hrd_layer_set_idx[" + i4 + "]");
                if (i4 > 0) {
                    zArr2[i4] = cAVLCReader.readBool("cprms_present_flag[" + i4 + "]");
                } else {
                    zArr2[0] = true;
                }
                hrd_parameters(zArr2[i4], u, cAVLCReader);
            }
        }
        if (cAVLCReader.readBool("vps_extension_flag")) {
            while (cAVLCReader.moreRBSPData()) {
                cAVLCReader.readBool("vps_extension_data_flag");
            }
        }
        cAVLCReader.readTrailingBits();
        return 0;
    }

    public void profile_tier_level(int i, CAVLCReader cAVLCReader) {
        int i2 = 2;
        cAVLCReader.readU(2, "general_profile_space ");
        cAVLCReader.readBool("general_tier_flag");
        cAVLCReader.readU(5, "general_profile_idc");
        int i3 = 32;
        int i4 = 0;
        while (i4 < i3) {
            cAVLCReader.readBool("general_profile_compatibility_flag[" + i4 + "]");
            i4++;
            i3 = 32;
        }
        cAVLCReader.readBool("general_progressive_source_flag");
        cAVLCReader.readBool("general_interlaced_source_flag");
        cAVLCReader.readBool("general_non_packed_constraint_flag");
        cAVLCReader.readBool("general_frame_only_constraint_flag");
        cAVLCReader.readU(44, "general_reserved_zero_44bits");
        cAVLCReader.readU(8, "general_level_idc");
        boolean[] zArr = new boolean[i];
        boolean[] zArr2 = new boolean[i];
        int i5 = 0;
        while (i5 < i) {
            zArr[i5] = cAVLCReader.readBool("sub_layer_profile_present_flag[" + i5 + "]");
            zArr2[i5] = cAVLCReader.readBool("sub_layer_level_present_flag[" + i5 + "]");
            i5++;
            i3 = 32;
            i2 = 2;
        }
        if (i > 0) {
            for (int i6 = i; i6 < 8; i6++) {
                cAVLCReader.readU(i2, "reserved_zero_2bits");
            }
        }
        int[] iArr = new int[i2];
        iArr[1] = i3;
        iArr[0] = i;
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr);
        for (int i7 = 0; i7 < i; i7++) {
            if (zArr[i7]) {
                cAVLCReader.readU(2, "sub_layer_profile_space[" + i7 + "]");
                cAVLCReader.readBool("sub_layer_tier_flag[" + i7 + "]");
                cAVLCReader.readU(5, "sub_layer_profile_idc[" + i7 + "]");
                int i8 = 0;
                do {
                    zArr3[i7][i8] = cAVLCReader.readBool("sub_layer_profile_compatibility_flag[" + i7 + "][" + i8 + "]");
                    i8++;
                } while (i8 < 32);
                cAVLCReader.readBool("sub_layer_progressive_source_flag[" + i7 + "]");
                cAVLCReader.readBool("sub_layer_interlaced_source_flag[" + i7 + "]");
                cAVLCReader.readBool("sub_layer_non_packed_constraint_flag[" + i7 + "]");
                cAVLCReader.readBool("sub_layer_frame_only_constraint_flag[" + i7 + "]");
                cAVLCReader.readNBit(44, "reserved");
            }
            if (zArr2[i7]) {
                cAVLCReader.readU(8, "sub_layer_level_idc");
            }
        }
    }

    private void hrd_parameters(boolean z, int i, CAVLCReader cAVLCReader) {
        boolean bool;
        boolean bool2;
        boolean bool3;
        if (z) {
            bool = cAVLCReader.readBool("nal_hrd_parameters_present_flag");
            bool2 = cAVLCReader.readBool("vcl_hrd_parameters_present_flag");
            if (!bool && !bool2) {
                bool3 = false;
            } else {
                bool3 = cAVLCReader.readBool("sub_pic_hrd_params_present_flag");
                if (bool3) {
                    cAVLCReader.readU(8, "tick_divisor_minus2");
                    cAVLCReader.readU(5, "du_cpb_removal_delay_increment_length_minus1");
                    cAVLCReader.readBool("sub_pic_cpb_params_in_pic_timing_sei_flag");
                    cAVLCReader.readU(5, "dpb_output_delay_du_length_minus1");
                }
                cAVLCReader.readU(4, "bit_rate_scale");
                cAVLCReader.readU(4, "cpb_size_scale");
                if (bool3) {
                    cAVLCReader.readU(4, "cpb_size_du_scale");
                }
                cAVLCReader.readU(5, "initial_cpb_removal_delay_length_minus1");
                cAVLCReader.readU(5, "au_cpb_removal_delay_length_minus1");
                cAVLCReader.readU(5, "dpb_output_delay_length_minus1");
            }
        } else {
            bool = false;
            bool2 = false;
            bool3 = false;
        }
        boolean[] zArr = new boolean[i];
        boolean[] zArr2 = new boolean[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 <= i; i2++) {
            if (!cAVLCReader.readBool("fixed_pic_rate_general_flag[" + i2 + "]")) {
                zArr[i2] = cAVLCReader.readBool("fixed_pic_rate_within_cvs_flag[" + i2 + "]");
            }
            if (zArr[i2]) {
                cAVLCReader.readUE("elemental_duration_in_tc_minus1[" + i2 + "]");
            } else {
                zArr2[i2] = cAVLCReader.readBool("low_delay_hrd_flag[" + i2 + "]");
            }
            if (!zArr2[i2]) {
                iArr[i2] = cAVLCReader.readUE("cpb_cnt_minus1[" + i2 + "]");
            }
            if (bool) {
                sub_layer_hrd_parameters(i2, iArr[i2], bool3, cAVLCReader);
            }
            if (bool2) {
                sub_layer_hrd_parameters(i2, iArr[i2], bool3, cAVLCReader);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isFirstOfAU(int r5, java.nio.ByteBuffer r6, java.util.List<java.nio.ByteBuffer> r7) {
        /*
            r4 = this;
            boolean r0 = r7.isEmpty()
            r3 = 1
            if (r0 == 0) goto L8
            return r3
        L8:
            int r0 = r7.size()
            int r0 = r0 - r3
            java.lang.Object r0 = r7.get(r0)
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            com.googlecode.mp4parser.authoring.tracks.h265.H265TrackImplOld$NalUnitHeader r0 = r4.getNalUnitHeader(r0)
            int r1 = r0.nalUnitType
            r0 = 31
            r2 = 0
            if (r1 > r0) goto L2c
            r1 = 1
        L1f:
            switch(r5) {
                case 32: goto L29;
                case 33: goto L29;
                case 34: goto L29;
                case 35: goto L29;
                case 36: goto L28;
                case 37: goto L28;
                case 38: goto L28;
                case 39: goto L29;
                case 40: goto L28;
                case 41: goto L29;
                case 42: goto L29;
                case 43: goto L29;
                case 44: goto L29;
                case 45: goto L28;
                case 46: goto L28;
                case 47: goto L28;
                case 48: goto L29;
                case 49: goto L29;
                case 50: goto L29;
                case 51: goto L29;
                case 52: goto L29;
                case 53: goto L29;
                case 54: goto L29;
                case 55: goto L29;
                default: goto L22;
            }
        L22:
            switch(r5) {
                case 0: goto L2e;
                case 1: goto L2e;
                case 2: goto L2e;
                case 3: goto L2e;
                case 4: goto L2e;
                case 5: goto L2e;
                case 6: goto L2e;
                case 7: goto L2e;
                case 8: goto L2e;
                case 9: goto L2e;
                default: goto L25;
            }
        L25:
            switch(r5) {
                case 16: goto L2e;
                case 17: goto L2e;
                case 18: goto L2e;
                case 19: goto L2e;
                case 20: goto L2e;
                case 21: goto L2e;
                default: goto L28;
            }
        L28:
            return r2
        L29:
            if (r1 == 0) goto L28
            return r3
        L2c:
            r1 = 0
            goto L1f
        L2e:
            r0 = 50
            byte[] r0 = new byte[r0]
            r6.position(r2)
            r6.get(r0)
            r0 = 2
            r6.position(r0)
            int r0 = com.coremedia.iso.IsoTypeReader.readUInt8(r6)
            if (r1 == 0) goto L47
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 <= 0) goto L47
            return r3
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.h265.H265TrackImplOld.isFirstOfAU(int, java.nio.ByteBuffer, java.util.List):boolean");
    }

    public void sub_layer_hrd_parameters(int i, int i2, boolean z, CAVLCReader cAVLCReader) {
        for (int i3 = 0; i3 <= i2; i3++) {
            cAVLCReader.readUE("bit_rate_value_minus1[" + i3 + "]");
            cAVLCReader.readUE("cpb_size_value_minus1[" + i3 + "]");
            if (z) {
                cAVLCReader.readUE("cpb_size_du_value_minus1[" + i3 + "]");
                cAVLCReader.readUE("bit_rate_du_value_minus1[" + i3 + "]");
            }
            cAVLCReader.readBool("cbr_flag[" + i3 + "]");
        }
    }
}
