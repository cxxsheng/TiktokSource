package kotlin.jvm.internal;

import X.C1771210w5E;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1772060w6b;
import X.C1772470w7G;
import X.C1773040w8B;
import X.C1795780wir;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.services.camera.MomentShootContext;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public class ALambdaS92S0210000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S0210000_35 aLambdaS92S0210000_35) {
        if (aLambdaS92S0210000_35.z2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(((Activity) aLambdaS92S0210000_35.l0).getWindow(), 128);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(((Activity) aLambdaS92S0210000_35.l0).getWindow(), 128);
        }
        ((SimpleOperateListener) aLambdaS92S0210000_35.l1).onCompleted(BaseOperateResult.Companion.createOK());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS92S0210000_35 aLambdaS92S0210000_35) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity currentActivity = ((BdpAppContext) aLambdaS92S0210000_35.l0).getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setKeepScreenOn(aLambdaS92S0210000_35.z2);
            ((SimpleOperateListener) aLambdaS92S0210000_35.l1).onCompleted(BaseOperateResult.Companion.createOK());
        } else {
            ((SimpleOperateListener) aLambdaS92S0210000_35.l1).onCompleted(BaseOperateResult.Companion.createInternalError("not found view"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS92S0210000_35 aLambdaS92S0210000_35) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity currentActivity = ((BdpAppContext) aLambdaS92S0210000_35.l0).getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setKeepScreenOn(aLambdaS92S0210000_35.z2);
            ((SimpleOperateListener) aLambdaS92S0210000_35.l1).onCompleted(BaseOperateResult.Companion.createOK());
        } else {
            ((SimpleOperateListener) aLambdaS92S0210000_35.l1).onCompleted(BaseOperateResult.Companion.createInternalError("not found view"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S0210000_35 aLambdaS92S0210000_35) {
        String str;
        String strLIZIZ;
        String tag;
        MutableLiveData mutableLiveData;
        NotesMomentTabChangedEvent notesMomentTabChangedEvent;
        NotesMomentTab curTab;
        String tag2;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData2;
        TabIndexChangeEvent value;
        MomentTabState curTab2;
        ((Ref.BooleanRef) aLambdaS92S0210000_35.l0).element = true;
        ((NowCameraPublishView) aLambdaS92S0210000_35.l1).LJJIII(null);
        C1772060w6b c1772060w6b = C1772060w6b.LIZ;
        int i = C1772470w7G.LJ;
        if (aLambdaS92S0210000_35.z2) {
            str = "auto";
        } else {
            str = "click";
        }
        Integer numValueOf = Integer.valueOf(C1795780wir.LIZ().getRelationService().LJI());
        NowCameraStageViewModel nowCameraStageViewModel = ((NowCameraPublishView) aLambdaS92S0210000_35.l1).s;
        c1772060w6b.getClass();
        C942780aX3 c942780aX3 = new C942780aX3();
        if (TextUtils.equals("click_confirm", "click_confirm")) {
            strLIZIZ = C1772060w6b.LIZIZ(i);
        } else {
            strLIZIZ = "click_main";
        }
        c942780aX3.LIZLLL("status_mode", strLIZIZ);
        c942780aX3.LIZLLL("enter_method", str);
        c942780aX3.LIZLLL("is_direct_shoot", "0");
        if (numValueOf != null) {
            numValueOf.intValue();
            c942780aX3.LIZ(numValueOf.intValue(), "select_num");
        }
        c942780aX3.LIZLLL("enter_method", "bottom_btn");
        String str2 = "";
        c942780aX3.LIZLLL("select_method", "");
        if (nowCameraStageViewModel == null || (mutableLiveData2 = nowCameraStageViewModel.i) == null || (value = mutableLiveData2.getValue()) == null || (curTab2 = value.getCurTab()) == null || (tag = curTab2.getTag()) == null) {
            tag = "";
        }
        c942780aX3.LIZLLL("camera_tab", tag);
        if (nowCameraStageViewModel != null && (mutableLiveData = nowCameraStageViewModel.k) != null && (notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) mutableLiveData.getValue()) != null && (curTab = notesMomentTabChangedEvent.getCurTab()) != null && (tag2 = curTab.getTag()) != null) {
            str2 = tag2;
        }
        c942780aX3.LIZLLL("camera_subtab", str2);
        C1771900w6L.LIZ("privacy_status_select", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS92S0210000_35 aLambdaS92S0210000_35) {
        MomentShootContext momentShootContext;
        String str;
        MutableLiveData<Result<MomentShootInfo>> mutableLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordEnd, fromReset : ");
        sb.append(aLambdaS92S0210000_35.z2);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        C1773040w8B.LIZIZ();
        MomentShootInfo momentShootInfo = (MomentShootInfo) aLambdaS92S0210000_35.l0;
        C1771210w5E c1771210w5E = ((ImShootView) aLambdaS92S0210000_35.l1).r;
        if (c1771210w5E != null) {
            momentShootContext = c1771210w5E.a;
        } else {
            momentShootContext = null;
        }
        momentShootInfo.setShootContext(momentShootContext);
        MomentShootViewModel momentShootViewModel = ((ImShootView) aLambdaS92S0210000_35.l1).k;
        if (momentShootViewModel != null && (mutableLiveData = momentShootViewModel.i) != null) {
            MomentShootInfo momentShootInfo2 = (MomentShootInfo) aLambdaS92S0210000_35.l0;
            Result.m1866constructorimpl(momentShootInfo2);
            mutableLiveData.postValue(Result.m1865boximpl(momentShootInfo2));
        }
        C942780aX3 c942780aX3 = new C942780aX3();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
        CloseFriendsCameraController cameraController = ((ImShootView) aLambdaS92S0210000_35.l1).getCameraController();
        if (cameraController != null && !cameraController.LIZLLL()) {
            str = "front";
        } else {
            str = "back";
        }
        c942780aX3.LJ("camera_direction", str, c940680aTf);
        c942780aX3.LJ("content_type", UGCMonitor.TYPE_VIDEO, c940680aTf);
        c942780aX3.LJ("pic_frame", "square", c940680aTf);
        C1771900w6L.LIZ("record_video", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0210000_35(BdpAppContext bdpAppContext, boolean z, SimpleOperateListener simpleOperateListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.z2 = z;
        this.l1 = simpleOperateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0210000_35(Ref.BooleanRef booleanRef, NowCameraPublishView nowCameraPublishView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = nowCameraPublishView;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0210000_35(boolean z, MomentShootInfo momentShootInfo, ImShootView imShootView, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = momentShootInfo;
        this.l1 = imShootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0210000_35(boolean z, Activity activity, SimpleOperateListener simpleOperateListener, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = activity;
        this.l1 = simpleOperateListener;
    }
}
