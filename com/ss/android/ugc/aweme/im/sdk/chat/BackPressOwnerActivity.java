package com.ss.android.ugc.aweme.im.sdk.chat;

import X.InterfaceC1834930xk0;
import X.InterfaceC1834940xk1;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class BackPressOwnerActivity extends BaseImAmeSSActivity implements IBackPressOwner {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));

    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.BackPressOwnerActivity", "com_ss_android_ugc_aweme_im_sdk_chat_BackPressOwnerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        if (fragments.size() > 0) {
            ActivityResultCaller activityResultCaller = (Fragment) fragments.get(fragments.size() - 1);
            if ((activityResultCaller instanceof InterfaceC1834940xk1) && ((InterfaceC1834940xk1) activityResultCaller).jN()) {
                return;
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.reversed((List) ((BackPressOwnerImpl) this.a.getValue()).a.getValue()).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1834930xk0) it.next()).onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner
    public final void addBackPressObserver(InterfaceC1834930xk0 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((BackPressOwnerImpl) this.a.getValue()).addBackPressObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner
    public final void removeBackPressObserver(InterfaceC1834930xk0 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((BackPressOwnerImpl) this.a.getValue()).removeBackPressObserver(observer);
    }
}
