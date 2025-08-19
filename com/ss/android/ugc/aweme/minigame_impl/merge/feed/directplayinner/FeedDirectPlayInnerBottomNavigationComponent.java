package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner;

import X.C0LOX;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C1676550tcY;
import X.InterfaceC551280Lcx;
import X.InterfaceC928370a9o;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedInnerLandscapeAnimEvent;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class FeedDirectPlayInnerBottomNavigationComponent extends C0LOX implements InterfaceC551280Lcx {
    public String c;
    public View d;
    public final int e = R.layout.__res_0x7f0d25b0;

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0LOV
    public final int LJIJJ() {
        return this.e;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        String appId;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        Intrinsics.checkNotNullParameter(type, "type");
        C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(this.c);
        if (c1676200tbzLJIILL != null && (feedDirectPlayCardInfo = c1676200tbzLJIILL.LIZJ) != null) {
            appId = feedDirectPlayCardInfo.getAppId();
        } else {
            appId = null;
        }
        C1676310tcA.LJI(appId);
        String str = this.c;
        if (str != null) {
            C1676310tcA.LIZJ.remove(str);
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        QLiveData<FeedInnerLandscapeAnimEvent> qLiveData;
        Intrinsics.checkNotNullParameter(type, "type");
        View view = this.d;
        if (view != null && view.getVisibility() == 0) {
            LJJ("mp_show", this.c);
        }
        FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
        if (feedDirectPlayCardViewModelLJIIL != null && (qLiveData = feedDirectPlayCardViewModelLJIIL.c) != null) {
            qLiveData.postValue(FeedInnerLandscapeAnimEvent.EXIT_ANIM_EVENT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(final boolean r8) {
        /*
            r7 = this;
            X.0LaC r0 = r7.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent r0 = r0.kV()
            X.0LP3 r0 = r0.LJJIII()
            android.view.View r3 = r0.getView()
            r6 = 0
            r5 = 0
            r4 = 1
            if (r3 == 0) goto L25
            if (r8 == 0) goto L74
            r2 = 1065353216(0x3f800000, float:1.0)
        L19:
            android.util.Property r1 = android.view.View.ALPHA
            float[] r0 = new float[r4]
            r0[r5] = r2
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r3, r1, r0)
            if (r3 != 0) goto L2a
        L25:
            android.animation.ObjectAnimator r3 = new android.animation.ObjectAnimator
            r3.<init>()
        L2a:
            X.0LaC r0 = r7.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent r0 = r0.kV()
            X.0LO2 r0 = r0.LJIJJLI()
            android.view.View r2 = r0.getView()
            if (r2 == 0) goto L4f
            if (r8 != 0) goto L43
            int r0 = r2.getHeight()
            float r6 = (float) r0
        L43:
            android.util.Property r1 = android.view.View.TRANSLATION_Y
            float[] r0 = new float[r4]
            r0[r5] = r6
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r2, r1, r0)
            if (r1 != 0) goto L54
        L4f:
            android.animation.ObjectAnimator r1 = new android.animation.ObjectAnimator
            r1.<init>()
        L54:
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            r0 = 2
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r5] = r3
            r0[r4] = r1
            r2.playTogether(r0)
            r0 = 50
            r2.setDuration(r0)
            X.0tc7 r0 = new X.0tc7
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r2, r0)
            r2.start()
            return
        L74:
            r2 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerBottomNavigationComponent.LJJI(boolean):void");
    }

    @Override // X.C0LOV
    public final void LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        String str = (String) LJIILL().getConfig().LIZ("mp_name");
        String str2 = (String) LJIILL().getConfig().LIZ("version_num");
        String str3 = (String) LJIILL().getConfig().LIZ("scene_desc");
        String str4 = (String) LJIILL().getConfig().LIZ("content_id");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        String string = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
        if (!TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append(' ');
            sb2.append(str4);
            String string2 = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb2)).toString();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string);
            sb3.append('\n');
            sb3.append(string2);
            string = StringBuilderCache.release(sb3);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ii__res_0x7f0a3afc);
        if (textView != null) {
            textView.setText(string);
        }
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ii_);
        LJIILL().y80(Reflection.getOrCreateKotlinClass(C1676550tcY.class), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 379));
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ = LJIILL().kV().LJJ();
        if (loadMoreFrameLayoutLJJ != null) {
            loadMoreFrameLayoutLJJ.setLoadMoreWithEmptyStatusListener(new InterfaceC928370a9o() { // from class: X.0tcX
                @Override // X.InterfaceC928370a9o
                public final /* synthetic */ void Cc() {
                }

                @Override // X.InterfaceC928370a9o
                public final void onLoadMore() {
                    C1115780f25.LIZ(DuxToastV2.INSTANCE, this.a.LJIILL().getActivity(), "当前为测试模式最后一条视频\n如仍未出卡，请自查失败原因", 3000);
                }
            });
        }
    }

    public static void LJJ(String str, String str2) {
        EventJsonBuilder eventJsonBuilderLJIIJJI = C1676310tcA.LJIIJJI(str2, null);
        eventJsonBuilderLJIIJJI.addValuePair("launch_from", "test_env");
        eventJsonBuilderLJIIJJI.addValuePair(Scene.SCENE_SERVICE, MicroConstants.Scene.TEST_ENV);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventJsonBuilderLJIIJJI.build(), "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerBottomNavigationComponent", "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerBottomNavigationComponent", "commitCommonEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
