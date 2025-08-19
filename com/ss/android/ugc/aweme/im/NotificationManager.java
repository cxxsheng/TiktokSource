package com.ss.android.ugc.aweme.im;

import X.C0HDD;
import X.C0W5X;
import X.C1728540uyP;
import X.C1736950vBy;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1865790yXm;
import X.C3104012d;
import X.C579310Mh4;
import X.C776902tw;
import X.InterfaceC1828280xZH;
import Y.AContinuationS687S0100000_42;
import Y.ADListenerS436S0200000_36;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketUtilService;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMDetailOptSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class NotificationManager implements INotificationManager, C0W5X {
    public static volatile NotificationManager w;
    public WeakReference<Activity> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10436m;
    public boolean n;
    public boolean o;
    public int p;
    public WeakReference<Activity> q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10437t;
    public final Keva u;
    public boolean v;

    public static NotificationManager LIZIZ() {
        if (w == null) {
            synchronized (NotificationManager.class) {
                if (w == null) {
                    w = new NotificationManager();
                }
            }
        }
        return w;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJIJIIJIL() {
    }

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LIZLLL() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJI() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJ() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJIFFI() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJIIJ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJIJ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final int LJJIJL() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJI() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJL() {
        return this.f10436m;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJZ() {
        return this.f10437t;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJLIIL() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJFF() {
        if (!this.h) {
            PlatformAbility.LIZIZ.getAwemeNotice().LJIILL();
        }
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJIILLIIL() {
        PlatformAbility.LIZIZ.getInnerPush().LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final Activity getCurrentActivity() {
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static INotificationManager LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INotificationManager.class, false);
        if (serviceFromMap != null) {
            return (INotificationManager) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJIIZ() {
        Task.delay(500L).continueWith(new AContinuationS687S0100000_42(this, 5), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJZI() {
        if (this.i && C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJIL() {
        if (!this.f10437t && InnerPushIMDetailOptSettings.INSTANCE.getEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use cache imInnerPushHideDetailCache = ");
            sb.append(this.v);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return this.v;
        }
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJJJLI() {
        if (!LJ(null) && !LJIIL(null)) {
            PlatformAbility.LIZIZ.getInnerPush().LIZJ(!r0.getInnerPush().LIZIZ());
            this.n = false;
        } else {
            PlatformAbility.LIZIZ.getInnerPush().LJIILJJIL();
            this.n = false;
        }
    }

    public NotificationManager() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        this.b = platformAbility.getPerfOpt().LJJIIZI();
        this.c = platformAbility.getPerfOpt().LJIJI();
        this.d = platformAbility.getPerfOpt().LJJ();
        this.g = -1;
        this.l = true;
        this.f10436m = C1754050vdY.LJ().LIZ.getBoolean("enable_im_vibrate", false);
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        this.u = repo;
        this.v = repo.getBoolean("im_inner_push_show_detail", this.k);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJIIJZLJL() {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInHalfChatRoom ");
        Activity activityLIZ = C1728540uyP.LIZ();
        Fragment fragmentFindFragmentByTag = null;
        if (activityLIZ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityLIZ;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null && (supportFragmentManager2 = fragmentActivity.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager2.findFragmentByTag("half_chat_dialog_fragment");
        }
        sb.append(fragmentFindFragmentByTag);
        sb.append("  ");
        sb.append(this.p);
        StringBuilderCache.release(sb);
        Activity activityLIZ2 = C1728540uyP.LIZ();
        if ((!(activityLIZ2 instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) activityLIZ2) == null || (supportFragmentManager = fragmentActivity2.getSupportFragmentManager()) == null || supportFragmentManager.findFragmentByTag("half_chat_dialog_fragment") == null) && this.p == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJIJI(boolean z) {
        this.s = z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJI(int i) {
        this.g = i;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJJI(Integer num) {
        if (num != null) {
            num.intValue();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJII(Activity activity) {
        return PlatformAbility.LIZIZ.getAwemeMain().U(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJIIIIZZ(Activity activity) {
        return C1754270vdu.LIZIZ().LJIIIIZZ(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        L9:
            r2.j = r1
            return
        Lc:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.NotificationManager.LJIIJJI(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJIILJJIL(boolean z) {
        this.c = z;
        PlatformAbility.LIZIZ.getPerfOpt().LJJIIJ(this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        L9:
            r2.l = r1
            return
        Lc:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.NotificationManager.LJIILL(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJIIZILJ(Activity activity) {
        String localClassName;
        if (activity != null) {
            localClassName = activity.getLocalClassName();
        } else {
            localClassName = null;
        }
        return TextUtils.equals(localClassName, "com.rocket.android.rtc.ui.AVCallActivity");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        L9:
            r2.f = r1
            return
        Lc:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.NotificationManager.LJIJ(java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        L9:
            r2.h = r1
            return
        Lc:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.NotificationManager.LJIL(java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        L9:
            r2.b = r1
            return
        Lc:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.NotificationManager.LJJIJIIJI(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJIJLIJ(boolean z) {
        this.d = z;
        PlatformAbility.LIZIZ.getPerfOpt().LJIJ(this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lc
        L9:
            r2.e = r1
            return
        Lc:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.NotificationManager.LJJJJIZL(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJLL(Activity activity) {
        if (activity == null) {
            return false;
        }
        return TextUtils.equals(activity.getLocalClassName(), "shortvideo.mvtemplate.choosemedia.MvChoosePhotoActivity");
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean isInRedPacket(Activity activity) {
        IRedPacketUtilService iRedPacketUtilServiceLIZ;
        if (activity == null || (iRedPacketUtilServiceLIZ = RedPacketUtilService.LIZ()) == null) {
            return false;
        }
        return iRedPacketUtilServiceLIZ.isInRedPacket(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJIIIZ(Activity activity) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAwemeMain().isMainActivity(activity) && platformAbility.getAwemeMain().b0(activity)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJIIL(Activity activity) {
        if (!LJII(activity) && !LJJJ(activity, Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJIJJ(final boolean z) {
        if (!z) {
            Task.delay(500L).continueWith(new Continuation() { // from class: X.15iE
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    PlatformAbility.LIZIZ.getInnerPush().LIZJ(true);
                    this.a.o = z;
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else {
            this.o = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJII(Activity activity) {
        String localClassName;
        if (activity == null || (localClassName = activity.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.creama.ImPictureSwitchCameraActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJIII(Activity activity) {
        String localClassName;
        if (activity == null || (localClassName = activity.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "story.shootvideo.record.StoryRecordActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJIIZI(boolean z) {
        boolean z2;
        this.f10436m = z;
        if (C776902tw.LIZ) {
            if (z && this.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f10436m = z2;
        }
        C1754050vdY.LJ().LIZ.storeBoolean("enable_im_vibrate", z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJIJIL(FragmentActivity fragmentActivity) {
        String localClassName;
        if (fragmentActivity != null && (localClassName = fragmentActivity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.sdk.messagepageactivity.MessagePageActivity", false, 2, (Object) null)) {
            C579310Mh4.LIZJ().getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJ(Activity activity) {
        String localClassName;
        if (activity == null || (localClassName = activity.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LiveFeedActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Activity activity) {
        String localClassName;
        String localClassName2 = null;
        if (activity != null) {
            localClassName = activity.getLocalClassName();
        } else {
            localClassName = null;
        }
        if (!TextUtils.equals(localClassName, "miniapp.views.MiniAppListH5Activity")) {
            if (activity != null) {
                localClassName2 = activity.getLocalClassName();
            }
            if (!TextUtils.equals(localClassName2, "miniapp.RecentlyUsedMicroAppActivity")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJIILIIL(Activity activity) {
        String localClassName;
        if (activity == null || (localClassName = activity.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.sdk.messagepageactivity.MessagePageActivity", false, 2, (Object) null)) {
            C579310Mh4.LIZJ().getClass();
            if (!C1736950vBy.LJIIIZ(activity)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJJJ(Activity activity) {
        String localClassName;
        Activity activity2 = null;
        if (activity != null) {
            localClassName = activity.getLocalClassName();
        } else {
            localClassName = null;
        }
        if (!TextUtils.equals(localClassName, "im.business.chat.root.HalfChatRoomActivity")) {
            WeakReference<Activity> weakReference = this.q;
            if (weakReference != null) {
                activity2 = weakReference.get();
            }
            if (!Intrinsics.areEqual(activity2, activity)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJJJJL(boolean z) {
        this.k = z;
        if (InnerPushIMDetailOptSettings.INSTANCE.getEnable()) {
            this.v = z;
            this.u.storeBoolean("im_inner_push_show_detail", z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPush setImInnerPushHideDetail ");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public static boolean LIZJ(Activity activity) {
        if (activity != null) {
            String localClassName = activity.getLocalClassName();
            if (localClassName != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName2 = activity.getLocalClassName();
            if (localClassName2 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                return true;
            }
            String localClassName3 = activity.getLocalClassName();
            if (localClassName3 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "live.LiveBroadcastActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName4 = activity.getLocalClassName();
            if (localClassName4 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName4, (CharSequence) "live.TransparentLiveBroadcastActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName5 = activity.getLocalClassName();
            if (localClassName5 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName5, (CharSequence) "live.LiveShortVideoActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName6 = activity.getLocalClassName();
            if (localClassName6 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName6, (CharSequence) "detail.ui.LiveDetailActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName7 = activity.getLocalClassName();
            if (localClassName7 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName7, (CharSequence) "live.LiveBgBroadcastActivity", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJIL(Activity activity) {
        String localClassName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInMediaChoose ");
        if (activity != null) {
            localClassName = activity.getLocalClassName();
        } else {
            localClassName = null;
        }
        sb.append(localClassName);
        sb.append("  ");
        sb.append(this.p);
        StringBuilderCache.release(sb);
        if (activity != null) {
            String localClassName2 = activity.getLocalClassName();
            if (localClassName2 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "im.business.mediaselectpage.choose.MediaChooseActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName3 = activity.getLocalClassName();
            if (localClassName3 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "album.MvChoosePhotoActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName4 = activity.getLocalClassName();
            if (localClassName4 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName4, (CharSequence) "CropActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName5 = activity.getLocalClassName();
            if (localClassName5 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName5, (CharSequence) "im.sdk.media.preview.MediaPreviewActivity", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJLL(Activity activity) {
        String localClassName;
        if ((activity != null && (localClassName = activity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "shortvideo.ui.VideoRecordNewActivity", false, 2, (Object) null)) || PlatformAbility.LIZIZ.getAvTools().LJIILLIIL()) {
            return true;
        }
        if (activity != null) {
            String localClassName2 = activity.getLocalClassName();
            if (localClassName2 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "xemoji.record.XmojiFaceRecordActivity", false, 2, (Object) null)) {
                return true;
            }
            String localClassName3 = activity.getLocalClassName();
            if (localClassName3 != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "poi.content.PoiRecordActivity", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void onActivityPaused(Activity activity) {
        String localClassName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityPaused:");
        sb.append(activity);
        sb.append(" ActivityStack.getTopActivity()  ");
        Activity topActivity = ActivityStack.getTopActivity();
        String localClassName2 = null;
        if (topActivity != null) {
            localClassName = topActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        sb.append(localClassName);
        StringBuilderCache.release(sb);
        this.a = new WeakReference<>(null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getInnerPush().LIZIZ() && (InnerPushIMRefactorOpt.INSTANCE.enable() || LIZJ(activity) || LJJJLL(activity) || LJJIIJZLJL() || LJJJJJ(activity))) {
            this.n = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mIsAggregated  ");
            if (activity != null) {
                localClassName2 = activity.getLocalClassName();
            }
            sb2.append(localClassName2);
            StringBuilderCache.release(sb2);
            return;
        }
        this.n = false;
        platformAbility.getInnerPush().LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void onActivityResumed(Activity activity) {
        String localClassName;
        String localClassName2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResumed  mIsColdStart: ");
        sb.append(this.r);
        sb.append(" activity: ");
        Activity activity2 = null;
        if (activity != null) {
            localClassName = activity.getLocalClassName();
        } else {
            localClassName = null;
        }
        sb.append(localClassName);
        StringBuilderCache.release(sb);
        this.a = new WeakReference<>(activity);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if ((platformAbility.getAwemeMain().isMainActivity(activity) || platformAbility.getTeen().LJFF(activity)) && this.r) {
            this.r = false;
            return;
        }
        if (platformAbility.getInnerPush().LIZIZ()) {
            return;
        }
        if (LJJIIJZLJL()) {
            if (activity != null) {
                localClassName2 = activity.getLocalClassName();
            } else {
                localClassName2 = null;
            }
            if (!TextUtils.equals(localClassName2, "im.business.chat.root.HalfChatRoomActivity") && this.p != 2) {
                WeakReference<Activity> weakReference = this.q;
                if (weakReference != null) {
                    activity2 = weakReference.get();
                }
                if (!Intrinsics.areEqual(activity2, activity) && !C1865790yXm.LJIIIIZZ() && !C1865790yXm.LJIIIZ()) {
                    if (!LIZ().LJIIZILJ(C1740710vI2.LJ())) {
                        if (LIZ().isInRedPacket(C1740710vI2.LJ()) || C1865790yXm.LJIIJJI()) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (!LJ(activity) && !LJIIL(activity)) {
            if (!LJJJLL(activity) && !LIZJ(activity) && !this.o) {
                if (!LJJIIJZLJL() || (LJJIIJZLJL() && !LJJIL(activity) && !LJJIII(activity))) {
                    platformAbility.getInnerPush().LIZJ(this.n);
                    this.n = false;
                    return;
                }
                return;
            }
            return;
        }
        platformAbility.getInnerPush().LJIILJJIL();
        this.n = false;
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(settings, "settings");
        boolean z12 = true;
        this.f10437t = true;
        if (settings.LLJL() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (settings.q() <= 1 && settings.LLJL() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (C3104012d.LIZ) {
            if (settings.q() <= 1 && settings.LLLJL() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.h = z10;
            if (settings.LLLI() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.l = z11;
        } else {
            if (settings.q() <= 1 && settings.LLLLIL() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.h = z3;
            if (settings.LLJJI() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.l = z4;
        }
        if (settings.q() <= 1 && settings.LLJLILLLLZIIL() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.c = z5;
        if (settings.q() <= 1 && settings.LLJLIL() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.d = z6;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getPerfOpt().LJJJJJL(this.b);
        platformAbility.getPerfOpt().LJJIIJ(this.c);
        platformAbility.getPerfOpt().LJIJ(this.d);
        if ((settings.q() == 0 || settings.q() == 2) && settings.LLLLIL() > 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.i = z7;
        LJJJI(Integer.valueOf(settings.LLZLLLL()));
        if (settings.LLLLLZ() == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.j = z8;
        if (settings.Y4 == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        LJJJJJL(z9);
        platformAbility.getFollowFeed().LJII(settings.LLJILJIL());
        if (settings.LLJZ() != 1) {
            z12 = false;
        }
        LJJIIZI(z12);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void LJJIZ(int i, FragmentActivity fragmentActivity) {
        this.p = i;
        this.q = new WeakReference<>(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (PlatformAbility.LIZIZ.getAwemeMain().isMainActivity(activity)) {
            this.r = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final boolean LJJJ(Activity activity, Boolean bool) {
        boolean zBooleanValue;
        String localClassName;
        String localClassName2;
        if (activity != null && (((localClassName = activity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.business.chat.root.ChatRoomActivity", false, 2, (Object) null)) || ((localClassName2 = activity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "im.sdk.redpacket.RedPacketSendActivity", false, 2, (Object) null)))) {
            return true;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c1736950vByLIZJ.getClass();
        if (C1736950vBy.LJII(activity, zBooleanValue)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.INotificationManager
    public final ViewGroup LJIJJLI(Activity activity, DialogInterface.OnDismissListener onDismissListener) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Object next;
        Dialog dialog;
        ViewGroup decorView;
        if (activity instanceof InterfaceC1828280xZH) {
            return ((InterfaceC1828280xZH) activity).getDecorView();
        }
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Iterator<T> it = fragments.iterator();
            while (true) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                if (it.hasNext()) {
                    next = it.next();
                    Fragment fragment = (Fragment) next;
                    if ((fragment instanceof DialogFragment) && fragment.isVisible()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ActivityResultCaller activityResultCaller = (Fragment) next;
            if (activityResultCaller != null && (dialog = ((DialogFragment) activityResultCaller).getDialog()) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS436S0200000_36(activityResultCaller, onDismissListener, 0));
                if (activityResultCaller instanceof InterfaceC1828280xZH) {
                    decorView = ((InterfaceC1828280xZH) activityResultCaller).getDecorView();
                } else {
                    Window window = dialog.getWindow();
                    if (window != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    }
                    decorView = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                }
                if (decorView != null) {
                    return decorView;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
    }
}
