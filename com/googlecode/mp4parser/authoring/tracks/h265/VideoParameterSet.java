package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;

/* loaded from: classes41.dex */
public class VideoParameterSet {
    public ByteBuffer vps;
    public int vps_parameter_set_id;

    public ByteBuffer toByteBuffer() {
        return this.vps;
    }

    public VideoParameterSet(ByteBuffer byteBuffer) {
        int i;
        this.vps = byteBuffer;
        CAVLCReader cAVLCReader = new CAVLCReader(Channels.newInputStream(new ByteBufferByteChannel((ByteBuffer) byteBuffer.position(0))));
        this.vps_parameter_set_id = cAVLCReader.readU(4, "vps_parameter_set_id");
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
