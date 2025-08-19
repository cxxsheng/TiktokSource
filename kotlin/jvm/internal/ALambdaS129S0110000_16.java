package kotlin.jvm.internal;

import X.C0TQG;
import X.C0TQR;
import X.C11HA;
import X.C1473905j4;
import X.C1IC9;
import X.C2317371Fga;
import X.C750610TPs;
import X.InterfaceC685240QnX;
import X.InterfaceC695430R9m;
import android.content.res.Resources;
import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.biz.CreationXBizAlbumComponent;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.duet.switchmain.DuetSwitchMainUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.toolbar.optimize.config.SpeedConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ALambdaS129S0110000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        boolean z = false;
        if (!aLambdaS129S0110000_16.z1 && ((VideoImageMixedControllerV2) aLambdaS129S0110000_16.l0).LJIIIIZZ.size() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        if (!((CameraComponentModel) aLambdaS129S0110000_16.l0).s.s) {
            boolean z = aLambdaS129S0110000_16.z1;
        }
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        SpeedConfig speedConfig = (SpeedConfig) aLambdaS129S0110000_16.l0;
        InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) speedConfig.p.getValue(speedConfig, SpeedConfig.A[1]);
        if (interfaceC685240QnX != null) {
            interfaceC685240QnX.vX0(aLambdaS129S0110000_16.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        InterfaceC695430R9m interfaceC695430R9m;
        if (!aLambdaS129S0110000_16.z1 && (interfaceC695430R9m = (InterfaceC695430R9m) ((DuetSwitchMainUIComponent) aLambdaS129S0110000_16.l0).p.getValue()) != null) {
            interfaceC695430R9m.hide();
        }
        DuetSwitchMainUIComponent duetSwitchMainUIComponent = (DuetSwitchMainUIComponent) aLambdaS129S0110000_16.l0;
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) duetSwitchMainUIComponent.q.getValue(duetSwitchMainUIComponent, DuetSwitchMainUIComponent.z[11]);
        if (recordRatioApiComponent != null) {
            recordRatioApiComponent.bb0(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        if (((VideoPublishEditModel) aLambdaS129S0110000_16.l0).extractFramesModel != null) {
            C2317371Fga.LJII.LJJJJJL().LJFF(((VideoPublishEditModel) aLambdaS129S0110000_16.l0).getEditContextModel().getCreationId(), new C11HA(null, false, aLambdaS129S0110000_16.z1, 0L, 0L, false, 123), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        final String str;
        final C0TQR c0tqrLJIIIZ;
        final String str2;
        ShortVideoContext shortVideoContext = ((CreationXBizAlbumComponent) aLambdaS129S0110000_16.l0).s0().b;
        final C750610TPs c750610TPsLJIILIIL = null;
        if (shortVideoContext == null || (str = shortVideoContext.F) == null) {
            str = "error";
        }
        ShortVideoContext shortVideoContext2 = ((CreationXBizAlbumComponent) aLambdaS129S0110000_16.l0).s0().b;
        if (shortVideoContext2 != null) {
            c0tqrLJIIIZ = C0TQG.LJIIIZ(shortVideoContext2, ((CreationXBizAlbumComponent) aLambdaS129S0110000_16.l0).s0().a);
        } else {
            c0tqrLJIIIZ = null;
        }
        ShortVideoContext shortVideoContext3 = ((CreationXBizAlbumComponent) aLambdaS129S0110000_16.l0).s0().b;
        if (shortVideoContext3 != null) {
            c750610TPsLJIILIIL = C0TQG.LJIILIIL(shortVideoContext3);
        }
        if (aLambdaS129S0110000_16.z1) {
            str2 = "next";
        } else {
            str2 = "close";
        }
        return new C1IC9(str, c0tqrLJIIIZ, c750610TPsLJIILIIL, str2) { // from class: X.1ICB

            @SerializedName("business_data")
            public final C750610TPs LJ;

            @SerializedName("where")
            public final String LJFF;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str, "goto_page", c0tqrLJIIIZ);
                Intrinsics.checkNotNullParameter(str, "creationId");
                this.LJ = c750610TPsLJIILIIL;
                this.LJFF = str2;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS129S0110000_16 aLambdaS129S0110000_16) {
        int i;
        View view = (View) aLambdaS129S0110000_16.l0;
        Resources resources = view.getResources();
        if (aLambdaS129S0110000_16.z1) {
            i = R.string.__res_0x7f11237a;
        } else {
            i = R.string.__res_0x7f112377;
        }
        C1473905j4.LIZ(view, resources.getString(i));
        ((View) aLambdaS129S0110000_16.l0).setFocusable(true);
        ((View) aLambdaS129S0110000_16.l0).setFocusableInTouchMode(true);
        ((View) aLambdaS129S0110000_16.l0).requestFocus();
        ((View) aLambdaS129S0110000_16.l0).setImportantForAccessibility(1);
        ((View) aLambdaS129S0110000_16.l0).performAccessibilityAction(64, null);
        ((View) aLambdaS129S0110000_16.l0).sendAccessibilityEvent(32768);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(VideoPublishEditModel videoPublishEditModel, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(View view, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(SpeedConfig speedConfig, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = speedConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(CameraComponentModel cameraComponentModel, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = cameraComponentModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(CreationXBizAlbumComponent creationXBizAlbumComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationXBizAlbumComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(boolean z, DuetSwitchMainUIComponent duetSwitchMainUIComponent, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = duetSwitchMainUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0110000_16(boolean z, VideoImageMixedControllerV2 videoImageMixedControllerV2, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = videoImageMixedControllerV2;
    }
}
