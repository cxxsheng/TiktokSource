package com.ss.android.ugc.aweme.search.component.keyboard.monitor;

import X.C1163270gGg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;

/* loaded from: classes20.dex */
public final class SearchKeyboardInfoMobEvent extends BaseSearchMobEvent<SearchKeyboardInfoMobEvent> {
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;

    public SearchKeyboardInfoMobEvent() {
        super("search_keyboard_info");
    }

    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        super.LJIIJ();
        long j = this.LJJIFFI;
        if (j > 0) {
            long j2 = this.LJJIIZ;
            if (j2 > j) {
                LJJI("keyboard_show_duration_click_to_end", String.valueOf(j2 - j));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("click_to_end: ");
                sb.append(this.LJJIIZ - this.LJJIFFI);
                C1163270gGg.LIZ(StringBuilderCache.release(sb));
            }
            long j3 = this.LJJII;
            long j4 = this.LJJIFFI;
            if (j3 > j4) {
                LJJI("keyboard_show_duration_click_to_router", String.valueOf(j3 - j4));
            }
        }
        long j5 = this.LJJII;
        if (j5 > 0) {
            long j6 = this.LJJIIJ;
            if (j6 > j5) {
                LJJI("keyboard_show_duration_router_to_start", String.valueOf(j6 - j5));
            }
            long j7 = this.LJJIIJZLJL;
            long j8 = this.LJJII;
            if (j7 > j8) {
                LJJI("keyboard_show_duration_router_to_prepare", String.valueOf(j7 - j8));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("router_to_prepare: ");
                sb2.append(this.LJJIIJZLJL - this.LJJII);
                C1163270gGg.LIZ(StringBuilderCache.release(sb2));
            }
            long j9 = this.LJJIIZ;
            long j10 = this.LJJII;
            if (j9 > j10) {
                LJJI("keyboard_show_duration_router_to_end", String.valueOf(j9 - j10));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("router_to_end: ");
                sb3.append(this.LJJIIZ - this.LJJII);
                C1163270gGg.LIZ(StringBuilderCache.release(sb3));
            }
        }
        long j11 = this.LJJIII;
        if (j11 > 0) {
            long j12 = this.LJJIIJ;
            if (j12 > 0 && this.LJJIIJZLJL > 0) {
                if (j12 > j11) {
                    LJJI("keyboard_show_duration_init_to_start", String.valueOf(j12 - j11));
                }
                long j13 = this.LJJIIJZLJL;
                long j14 = this.LJJIII;
                if (j13 > j14) {
                    LJJI("keyboard_show_duration_init_to_prepare", String.valueOf(j13 - j14));
                }
                long j15 = this.LJJIIZ;
                long j16 = this.LJJIII;
                if (j15 > j16) {
                    LJJI("keyboard_show_duration_init_to_end", String.valueOf(j15 - j16));
                }
                long j17 = this.LJJIIJZLJL;
                long j18 = this.LJJIIJ;
                if (j17 > j18) {
                    LJJI("keyboard_show_duration_start_to_prepare", String.valueOf(j17 - j18));
                }
                long j19 = this.LJJIIZ;
                long j20 = this.LJJIIJZLJL;
                if (j19 > j20) {
                    LJJI("keyboard_show_duration_prepare_to_end", String.valueOf(j19 - j20));
                }
            }
        }
    }
}
