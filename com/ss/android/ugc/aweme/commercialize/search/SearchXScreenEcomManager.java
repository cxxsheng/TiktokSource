package com.ss.android.ugc.aweme.commercialize.search;

import X.C1033040csd;
import android.view.View;
import com.bytedance.android.ec.common.api.IListenerHandle;
import com.bytedance.android.ec.common.api.IPageStateListener;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.search.SearchXScreenEcomManager;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class SearchXScreenEcomManager {
    public AwemeRawAd LIZ;
    public View LIZIZ;
    public IListenerHandle LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF = true;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 445));
    public final C1033040csd LJII = new IPageStateListener() { // from class: X.0csd
        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onCreate(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onDestroy(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageScroll(Map<String, ? extends Object> map, int i) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageWillClose(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageWillOpen(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPause(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onResume(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onStart(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onStop(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageDidOpen(Map<String, ? extends Object> map) {
            this.LIZ.LIZLLL = true;
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageDidClose(Map<String, ? extends Object> map) {
            if (this.LIZ.LJFF) {
                AdLogService.LJI().onAdEventWithRefer("landing_page", "slide_down", this.LIZ.LIZ, "seven_split_screen").LJIIIZ();
            } else {
                AdLogService.LJI().onAdEventWithRefer("landing_page", "close", this.LIZ.LIZ, "blank").LJIIIZ();
            }
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageExpandedStateChange(Map<String, ? extends Object> map, boolean z) {
            if (this.LIZ.LIZLLL && z) {
                AdLogService.LJI().onAdEventWithRefer("landing_page", "slide_up", this.LIZ.LIZ, "seven_split_screen").LJIIIZ();
            }
            this.LIZ.LIZLLL = !z;
        }

        @Override // com.bytedance.android.ec.common.api.IPageStateListener
        public final void onPageHeightChange(Map<String, ? extends Object> map, int i, int i2, float f) {
            QLiveData<Pair<Float, Float>> qLiveData;
            AdFeedPlayerVM adFeedPlayerVM = (AdFeedPlayerVM) this.LIZ.LJI.getValue();
            if (adFeedPlayerVM != null && (qLiveData = adFeedPlayerVM.y) != null) {
                qLiveData.postValue(new Pair<>(Float.valueOf(i), Float.valueOf(i2)));
            }
            SearchXScreenEcomManager searchXScreenEcomManager = this.LIZ;
            if (searchXScreenEcomManager.LIZLLL && f < 0.0f && searchXScreenEcomManager.LJ == 0) {
                searchXScreenEcomManager.LJ = System.currentTimeMillis();
                return;
            }
            if (i != 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            SearchXScreenEcomManager searchXScreenEcomManager2 = this.LIZ;
            if (jCurrentTimeMillis - searchXScreenEcomManager2.LJ >= 200) {
                return;
            }
            searchXScreenEcomManager2.LJFF = false;
        }
    };
}
