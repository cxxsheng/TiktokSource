package kotlin.jvm.internal;

import X.C1771900w6L;
import X.C1772060w6b;
import X.C942780aX3;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS38S1101000_35 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S1101000_35 aLambdaS38S1101000_35) {
        View view;
        BaseAppComponent component = ((NativeComponentService) ((LiveAuditManager) aLambdaS38S1101000_35.l1).getAppContext().getService(NativeComponentService.class)).getComponent(aLambdaS38S1101000_35.i2);
        if (component != null) {
            view = component.getView();
        } else {
            view = null;
        }
        if (view instanceof CommonLivePlayer) {
            ((BaseLivePlayer) view).auditNoPast(aLambdaS38S1101000_35.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S1101000_35 aLambdaS38S1101000_35) {
        String tag;
        MomentTabState curTab;
        NotesMomentTab curTab2;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData;
        TabIndexChangeEvent value;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData2;
        TabIndexChangeEvent value2;
        MomentTabState curTab3;
        C1772060w6b c1772060w6b = C1772060w6b.LIZ;
        int i = aLambdaS38S1101000_35.i2;
        String source = aLambdaS38S1101000_35.s0;
        NowCameraStageViewModel nowCameraStageViewModel = ((NowCameraPublishView) aLambdaS38S1101000_35.l1).s;
        c1772060w6b.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        C942780aX3 c942780aX3 = new C942780aX3();
        c942780aX3.LIZLLL("enter_from", "close_friends_moment");
        c942780aX3.LIZLLL("status_mode", C1772060w6b.LIZIZ(i));
        c942780aX3.LIZLLL("is_direct_shoot", "0");
        c942780aX3.LIZLLL("source", source);
        c942780aX3.LIZLLL("enter_method", "bottom_btn");
        String tag2 = "";
        if (nowCameraStageViewModel == null || (mutableLiveData2 = nowCameraStageViewModel.i) == null || (value2 = mutableLiveData2.getValue()) == null || (curTab3 = value2.getCurTab()) == null || (tag = curTab3.getTag()) == null) {
            tag = "";
        }
        c942780aX3.LIZLLL("camera_tab", tag);
        if (nowCameraStageViewModel != null && (mutableLiveData = nowCameraStageViewModel.i) != null && (value = mutableLiveData.getValue()) != null) {
            curTab = value.getCurTab();
        } else {
            curTab = null;
        }
        if (curTab == MomentTabState.NOTES_MOMENT) {
            NotesMomentTabChangedEvent notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) nowCameraStageViewModel.k.getValue();
            if (notesMomentTabChangedEvent != null && (curTab2 = notesMomentTabChangedEvent.getCurTab()) != null) {
                tag2 = curTab2.getTag();
            } else {
                tag2 = null;
            }
        }
        c942780aX3.LIZLLL("camera_subtab", tag2);
        C1771900w6L.LIZ("privacy_status_popup_show", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1101000_35(LiveAuditManager liveAuditManager, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = liveAuditManager;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1101000_35(int i, String str, NowCameraPublishView nowCameraPublishView, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.l1 = nowCameraPublishView;
    }
}
