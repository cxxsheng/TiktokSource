package com.bytedance.android.livesdkapi.model;

import X.C914190Zmw;
import X.InterfaceC1152704Wc;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class InnerContextEntity {
    public final WeakReference<Activity> LIZ;
    public final WeakReference<DialogFragment> LIZIZ;
    public final IVideoFloatManager.AutoFloatEnable LIZJ;
    public final int LIZLLL;
    public String LJ;
    public InnerFloatExtra LJFF;
    public final WeakReference<FrameLayout> LJI;
    public InterfaceC1152704Wc LJII;
    public HashMap<String, String> LJIIIIZZ;

    public /* synthetic */ InnerContextEntity() {
        throw null;
    }

    public static final class InnerFloatExtra {
        public FloatWindowBusinessLine businessLine;
        public boolean enableChangePosition;
        public boolean enableExtParams;
        public Long enterRoomId;
        public HashMap<String, String> extParams;
        public int floatViewHorizontalMargin;
        public boolean forceNewActivityWhenJumpRoom;
        public boolean forceNotSharedLiveClient;
        public boolean forceResumeWhenStop;
        public boolean forceUseSpecialRootView;
        public HashMap<String, String> mobParams;
        public boolean mute;
        public Function0<Unit> onClickListener;
        public Room outerRoom;
        public RelativeLayout.LayoutParams params;
        public boolean reportFloatRoomReturnFull;
        public String resolution;
        public C914190Zmw roomEnterConfig;
        public boolean skipCheckResumed;
        public boolean useNormalMode;
        public UserCustomJump userCustomJump;
        public String requestPage = "";
        public boolean finishOnClick = true;
        public boolean inBackGroud = true;
        public boolean whetherUnMuteWhenStop = true;
        public String enterFromMerge = "";
        public String enterMethod = "";

        public final FloatWindowBusinessLine getBusinessLine() {
            return this.businessLine;
        }

        public final boolean getEnableChangePosition() {
            return this.enableChangePosition;
        }

        public final boolean getEnableExtParams() {
            return this.enableExtParams;
        }

        public final String getEnterFromMerge() {
            return this.enterFromMerge;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public final Long getEnterRoomId() {
            return this.enterRoomId;
        }

        public final HashMap<String, String> getExtParams() {
            return this.extParams;
        }

        public final boolean getFinishOnClick() {
            return this.finishOnClick;
        }

        public final int getFloatViewHorizontalMargin() {
            return this.floatViewHorizontalMargin;
        }

        public final boolean getForceNewActivityWhenJumpRoom() {
            return this.forceNewActivityWhenJumpRoom;
        }

        public final boolean getForceNotSharedLiveClient() {
            return this.forceNotSharedLiveClient;
        }

        public final boolean getForceResumeWhenStop() {
            return this.forceResumeWhenStop;
        }

        public final boolean getForceUseSpecialRootView() {
            return this.forceUseSpecialRootView;
        }

        public final boolean getInBackGroud() {
            return this.inBackGroud;
        }

        public final HashMap<String, String> getMobParams() {
            return this.mobParams;
        }

        public final boolean getMute() {
            return this.mute;
        }

        public final Function0<Unit> getOnClickListener() {
            return this.onClickListener;
        }

        public final Room getOuterRoom() {
            return this.outerRoom;
        }

        public final RelativeLayout.LayoutParams getParams() {
            return this.params;
        }

        public final boolean getReportFloatRoomReturnFull() {
            return this.reportFloatRoomReturnFull;
        }

        public final String getRequestPage() {
            return this.requestPage;
        }

        public final String getResolution() {
            return this.resolution;
        }

        public final C914190Zmw getRoomEnterConfig() {
            return this.roomEnterConfig;
        }

        public final boolean getSkipCheckResumed() {
            return this.skipCheckResumed;
        }

        public final boolean getUseNormalMode() {
            return this.useNormalMode;
        }

        public final UserCustomJump getUserCustomJump() {
            return this.userCustomJump;
        }

        public final boolean getWhetherUnMuteWhenStop() {
            return this.whetherUnMuteWhenStop;
        }

        public final void clear() {
            this.enterRoomId = null;
            this.mobParams = null;
            this.mute = false;
        }

        public final void setBusinessLine(FloatWindowBusinessLine floatWindowBusinessLine) {
            this.businessLine = floatWindowBusinessLine;
        }

        public final void setEnableChangePosition(boolean z) {
            this.enableChangePosition = z;
        }

        public final void setEnableExtParams(boolean z) {
            this.enableExtParams = z;
        }

        public final void setEnterRoomId(Long l) {
            this.enterRoomId = l;
        }

        public final void setExtParams(HashMap<String, String> map) {
            this.extParams = map;
        }

        public final void setFinishOnClick(boolean z) {
            this.finishOnClick = z;
        }

        public final void setFloatViewHorizontalMargin(int i) {
            this.floatViewHorizontalMargin = i;
        }

        public final void setForceNewActivityWhenJumpRoom(boolean z) {
            this.forceNewActivityWhenJumpRoom = z;
        }

        public final void setForceNotSharedLiveClient(boolean z) {
            this.forceNotSharedLiveClient = z;
        }

        public final void setForceResumeWhenStop(boolean z) {
            this.forceResumeWhenStop = z;
        }

        public final void setForceUseSpecialRootView(boolean z) {
            this.forceUseSpecialRootView = z;
        }

        public final void setInBackGroud(boolean z) {
            this.inBackGroud = z;
        }

        public final void setMobParams(HashMap<String, String> map) {
            this.mobParams = map;
        }

        public final void setMute(boolean z) {
            this.mute = z;
        }

        public final void setOnClickListener(Function0<Unit> function0) {
            this.onClickListener = function0;
        }

        public final void setOuterRoom(Room room) {
            this.outerRoom = room;
        }

        public final void setParams(RelativeLayout.LayoutParams layoutParams) {
            this.params = layoutParams;
        }

        public final void setReportFloatRoomReturnFull(boolean z) {
            this.reportFloatRoomReturnFull = z;
        }

        public final void setResolution(String str) {
            this.resolution = str;
        }

        public final void setRoomEnterConfig(C914190Zmw c914190Zmw) {
            this.roomEnterConfig = c914190Zmw;
        }

        public final void setSkipCheckResumed(boolean z) {
            this.skipCheckResumed = z;
        }

        public final void setUseNormalMode(boolean z) {
            this.useNormalMode = z;
        }

        public final void setUserCustomJump(UserCustomJump userCustomJump) {
            this.userCustomJump = userCustomJump;
        }

        public final void setWhetherUnMuteWhenStop(boolean z) {
            this.whetherUnMuteWhenStop = z;
        }

        public final void setEnterFromMerge(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterFromMerge = str;
        }

        public final void setEnterMethod(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterMethod = str;
        }

        public final void setRequestPage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.requestPage = str;
        }
    }

    public final FrameLayout LIZIZ() {
        WeakReference<FrameLayout> weakReference = this.LJI;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static final class UserCustomJump {
        public boolean LIZ;
        public Function0<Boolean> LIZIZ = AFLambdaS320S0000000_22.get$arr$(580);
        public Function0<Unit> LIZJ;
        public Function0<Boolean> LIZLLL;
        public boolean LJ;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InnerContextEntity.UserCustomJump(enable=");
            sb.append(this.LIZ);
            sb.append(", enableClickActionPredict=");
            sb.append(this.LIZIZ);
            sb.append(", action=");
            sb.append(this.LIZJ);
            sb.append(", enableClickAnim=");
            sb.append(this.LIZLLL);
            sb.append(", isImmersed=");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setAction(Function0<Unit> function0) {
            this.LIZJ = function0;
        }

        public final void setEnable(boolean z) {
            this.LIZ = z;
        }
    }

    public final Activity LIZ() {
        WeakReference<DialogFragment> weakReference;
        DialogFragment dialogFragment;
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2 || (weakReference = this.LIZIZ) == null || (dialogFragment = weakReference.get()) == null) {
                return null;
            }
            return dialogFragment.getActivity();
        }
        WeakReference<Activity> weakReference2 = this.LIZ;
        if (weakReference2 == null) {
            return null;
        }
        return weakReference2.get();
    }

    public final int hashCode() {
        Activity activity;
        DialogFragment dialogFragment;
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.hashCode();
                }
                IVideoFloatManager.AutoFloatEnable autoFloatEnable = this.LIZJ;
                if (autoFloatEnable != null) {
                    return autoFloatEnable.hashCode();
                }
                return super.hashCode();
            }
            WeakReference<DialogFragment> weakReference = this.LIZIZ;
            if (weakReference != null && (dialogFragment = weakReference.get()) != null) {
                return dialogFragment.hashCode();
            }
            return super.hashCode();
        }
        WeakReference<Activity> weakReference2 = this.LIZ;
        if (weakReference2 != null && (activity = weakReference2.get()) != null) {
            return activity.hashCode();
        }
        return super.hashCode();
    }

    public final String toString() {
        Activity activity;
        String string;
        DialogFragment dialogFragment;
        String string2;
        String string3;
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.toString();
                }
                IVideoFloatManager.AutoFloatEnable autoFloatEnable = this.LIZJ;
                if (autoFloatEnable != null && (string3 = autoFloatEnable.toString()) != null) {
                    return string3;
                }
                return super.toString();
            }
            WeakReference<DialogFragment> weakReference = this.LIZIZ;
            if (weakReference != null && (dialogFragment = weakReference.get()) != null && (string2 = dialogFragment.toString()) != null) {
                return string2;
            }
            return super.toString();
        }
        WeakReference<Activity> weakReference2 = this.LIZ;
        if (weakReference2 != null && (activity = weakReference2.get()) != null && (string = activity.toString()) != null) {
            return string;
        }
        return super.toString();
    }

    public final boolean equals(Object obj) {
        InnerContextEntity innerContextEntity;
        Activity activity;
        DialogFragment dialogFragment;
        Object obj2 = null;
        if (obj instanceof InnerContextEntity) {
            innerContextEntity = (InnerContextEntity) obj;
        } else {
            innerContextEntity = null;
        }
        if (innerContextEntity == null || innerContextEntity.LIZLLL != this.LIZLLL) {
            return false;
        }
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.equals(obj);
                }
                return Intrinsics.areEqual(((InnerContextEntity) obj).LIZJ, this.LIZJ);
            }
            WeakReference<DialogFragment> weakReference = ((InnerContextEntity) obj).LIZIZ;
            if (weakReference != null) {
                dialogFragment = weakReference.get();
            } else {
                dialogFragment = null;
            }
            WeakReference<DialogFragment> weakReference2 = this.LIZIZ;
            if (weakReference2 != null) {
                obj2 = weakReference2.get();
            }
            return Intrinsics.areEqual(dialogFragment, obj2);
        }
        WeakReference<Activity> weakReference3 = ((InnerContextEntity) obj).LIZ;
        if (weakReference3 != null) {
            activity = weakReference3.get();
        } else {
            activity = null;
        }
        WeakReference<Activity> weakReference4 = this.LIZ;
        if (weakReference4 != null) {
            obj2 = weakReference4.get();
        }
        return Intrinsics.areEqual(activity, obj2);
    }

    public InnerContextEntity(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = 1;
        this.LJ = "";
        this.LIZ = new WeakReference<>(activity);
        Window window = activity.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJI = new WeakReference<>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null);
        this.LIZLLL = 1;
    }

    public InnerContextEntity(IVideoFloatManager.AutoFloatEnable context, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZLLL = 1;
        this.LJ = "";
        this.LIZJ = context;
        this.LJI = new WeakReference<>(rootView);
        this.LIZLLL = 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View] */
    public InnerContextEntity(DialogFragment fragment, FrameLayout frameLayout, InnerFloatExtra innerFloatExtra) {
        Window window;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZLLL = 1;
        this.LJ = "";
        this.LIZIZ = new WeakReference<>(fragment);
        if (innerFloatExtra == null || !innerFloatExtra.getForceUseSpecialRootView()) {
            Dialog dialog = fragment.getDialog();
            FrameLayout frameLayoutCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            frameLayoutCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            if (dialog != null && (window = dialog.getWindow()) != null) {
                frameLayoutCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            if ((frameLayoutCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) && frameLayoutCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                frameLayout = frameLayoutCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
        }
        this.LJI = new WeakReference<>(frameLayout);
        this.LIZLLL = 2;
    }
}
