package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.InputStream;
import java.lang.reflect.Array;

/* loaded from: classes41.dex */
public class SequenceParameterSetRbsp {
    private void scaling_list_data(CAVLCReader cAVLCReader) {
        int i;
        int i2;
        int i3;
        int i4 = 4;
        boolean[][] zArr = new boolean[4][];
        int[][] iArr = new int[4][];
        int[][] iArr2 = new int[2][];
        int[][][] iArr3 = new int[4][][];
        int i5 = 0;
        do {
            int i6 = 0;
            while (true) {
                int i7 = 6;
                if (i5 == 3) {
                    i = 2;
                } else {
                    i = 6;
                }
                if (i6 >= i) {
                    break;
                }
                if (i5 == 3) {
                    i2 = 2;
                } else {
                    i2 = 6;
                }
                zArr[i5] = new boolean[i2];
                if (i5 == 3) {
                    i3 = 2;
                } else {
                    i3 = 6;
                }
                iArr[i5] = new int[i3];
                if (i5 == 3) {
                    i7 = 2;
                }
                iArr3[i5] = new int[i7][];
                zArr[i5][i6] = cAVLCReader.readBool();
                if (!zArr[i5][i6]) {
                    iArr[i5][i6] = cAVLCReader.readUE("scaling_list_pred_matrix_id_delta[" + i5 + "][" + i6 + "]");
                } else {
                    int iMin = Math.min(64, 1 << ((i5 << 1) + 4));
                    int se = 8;
                    if (i5 > 1) {
                        int i8 = i5 - 2;
                        iArr2[i8][i6] = cAVLCReader.readSE("scaling_list_dc_coef_minus8[" + i5 + "- 2][" + i6 + "]");
                        se = 8 + iArr2[i8][i6];
                    }
                    iArr3[i5][i6] = new int[iMin];
                    for (int i9 = 0; i9 < iMin; i9++) {
                        se = ((se + cAVLCReader.readSE("scaling_list_delta_coef ")) + 256) % 256;
                        iArr3[i5][i6][i9] = se;
                    }
                }
                i6++;
                i4 = 4;
            }
            i5++;
        } while (i5 < i4);
    }

    public SequenceParameterSetRbsp(InputStream inputStream) {
        CAVLCReader cAVLCReader = new CAVLCReader(inputStream);
        cAVLCReader.readNBit(4, "sps_video_parameter_set_id");
        int nBit = (int) cAVLCReader.readNBit(3, "sps_max_sub_layers_minus1");
        cAVLCReader.readBool("sps_temporal_id_nesting_flag");
        profile_tier_level(nBit, cAVLCReader);
        cAVLCReader.readUE("sps_seq_parameter_set_id");
        if (cAVLCReader.readUE("chroma_format_idc") == 3) {
            cAVLCReader.read1Bit();
            cAVLCReader.readUE("pic_width_in_luma_samples");
            cAVLCReader.readUE("pic_width_in_luma_samples");
            if (cAVLCReader.readBool("conformance_window_flag")) {
                cAVLCReader.readUE("conf_win_left_offset");
                cAVLCReader.readUE("conf_win_right_offset");
                cAVLCReader.readUE("conf_win_top_offset");
                cAVLCReader.readUE("conf_win_bottom_offset");
            }
        }
        cAVLCReader.readUE("bit_depth_luma_minus8");
        cAVLCReader.readUE("bit_depth_chroma_minus8");
        cAVLCReader.readUE("log2_max_pic_order_cnt_lsb_minus4");
        for (int i = cAVLCReader.readBool("sps_sub_layer_ordering_info_present_flag") ? 0 : nBit; i <= nBit; i++) {
            cAVLCReader.readUE("sps_max_dec_pic_buffering_minus1[" + i + "]");
            cAVLCReader.readUE("sps_max_num_reorder_pics[" + i + "]");
            cAVLCReader.readUE("sps_max_latency_increase_plus1[" + i + "]");
        }
        cAVLCReader.readUE("log2_min_luma_coding_block_size_minus3");
        cAVLCReader.readUE("log2_diff_max_min_luma_coding_block_size");
        cAVLCReader.readUE("log2_min_transform_block_size_minus2");
        cAVLCReader.readUE("log2_diff_max_min_transform_block_size");
        cAVLCReader.readUE("max_transform_hierarchy_depth_inter");
        cAVLCReader.readUE("max_transform_hierarchy_depth_intra");
        if (cAVLCReader.readBool("scaling_list_enabled_flag") && cAVLCReader.readBool("sps_scaling_list_data_present_flag")) {
            scaling_list_data(cAVLCReader);
        }
        cAVLCReader.readBool("amp_enabled_flag");
        cAVLCReader.readBool("sample_adaptive_offset_enabled_flag");
        if (cAVLCReader.readBool("pcm_enabled_flag")) {
            cAVLCReader.readNBit(4, "pcm_sample_bit_depth_luma_minus1");
            cAVLCReader.readNBit(4, "pcm_sample_bit_depth_chroma_minus1");
            cAVLCReader.readUE("log2_min_pcm_luma_coding_block_size_minus3");
        }
    }

    private void profile_tier_level(int i, CAVLCReader cAVLCReader) {
        cAVLCReader.readU(2, "general_profile_space");
        cAVLCReader.readBool("general_tier_flag");
        cAVLCReader.readU(5, "general_profile_idc");
        int i2 = 32;
        int i3 = 0;
        do {
            cAVLCReader.readBool();
            i3++;
        } while (i3 < 32);
        cAVLCReader.readBool("general_progressive_source_flag");
        cAVLCReader.readBool("general_interlaced_source_flag");
        cAVLCReader.readBool("general_non_packed_constraint_flag");
        cAVLCReader.readBool("general_frame_only_constraint_flag");
        cAVLCReader.readNBit(44, "general_reserved_zero_44bits");
        cAVLCReader.readByte();
        boolean[] zArr = new boolean[i];
        boolean[] zArr2 = new boolean[i];
        int i4 = 0;
        while (i4 < i) {
            zArr[i4] = cAVLCReader.readBool("sub_layer_profile_present_flag[" + i4 + "]");
            zArr2[i4] = cAVLCReader.readBool("sub_layer_level_present_flag[" + i4 + "]");
            i4++;
            i2 = 32;
        }
        if (i > 0) {
            for (int i5 = i; i5 < 8; i5++) {
                cAVLCReader.readU(2, "reserved_zero_2bits[" + i5 + "]");
            }
        }
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i, i2);
        for (int i6 = 0; i6 < i; i6++) {
            if (zArr[i6]) {
                cAVLCReader.readU(2, "sub_layer_profile_space[" + i6 + "]");
                cAVLCReader.readBool("sub_layer_tier_flag[" + i6 + "]");
                cAVLCReader.readU(5, "sub_layer_profile_idc[" + i6 + "]");
                int i7 = 0;
                do {
                    zArr3[i6][i7] = cAVLCReader.readBool("sub_layer_profile_compatibility_flag[" + i6 + "][" + i7 + "]");
                    i7++;
                } while (i7 < 32);
                cAVLCReader.readBool("sub_layer_progressive_source_flag[" + i6 + "]");
                cAVLCReader.readBool("sub_layer_interlaced_source_flag[" + i6 + "]");
                cAVLCReader.readBool("sub_layer_non_packed_constraint_flag[" + i6 + "]");
                cAVLCReader.readBool("sub_layer_frame_only_constraint_flag[" + i6 + "]");
                cAVLCReader.readNBit(44);
            }
            if (zArr2[i6]) {
                cAVLCReader.readU(8, "sub_layer_level_idc[" + i6 + "]");
            }
        }
    }
}
