package kotlin.jvm.internal;

import X.C0R1X;
import X.C0R63;
import X.C692300Qyv;
import X.C694390R5m;
import X.C700350RSk;
import X.InterfaceC419010GOi;
import X.InterfaceC684500QmL;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper.MultiEditMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.gamora.editor.filter.indicator.EditFilterIndicatorState;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS7S0120000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0120000_16 aLambdaS7S0120000_16, Object obj) {
        EditFilterIndicatorState setState = (EditFilterIndicatorState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS7S0120000_16.z1, aLambdaS7S0120000_16.z2, (FilterBean) aLambdaS7S0120000_16.l0, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0120000_16 aLambdaS7S0120000_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MultiEditMobEventHelper.LIZ();
        if (aLambdaS7S0120000_16.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLIZ.appendParam("is_warn_shown", str);
        if (aLambdaS7S0120000_16.z1) {
            str2 = "single";
        } else {
            str2 = "multiple";
        }
        eventMapBuilderLIZ.appendParam("segment_type", str2);
        eventMapBuilderLIZ.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS7S0120000_16.l0));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0120000_16 aLambdaS7S0120000_16, Object obj) {
        String shootEnterFrom;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = ((AvAlbumModel) aLambdaS7S0120000_16.l0).c;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("shoot_way", str);
        ShortVideoContext shortVideoContext = ((AvAlbumModel) aLambdaS7S0120000_16.l0).b;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        creativeMobEvent.appendParam("enter_from", ((AvAlbumModel) aLambdaS7S0120000_16.l0).d);
        creativeMobEvent.appendParam("content_type", ((AvAlbumModel) aLambdaS7S0120000_16.l0).h);
        creativeMobEvent.appendParam("creation_id", ((AvAlbumModel) aLambdaS7S0120000_16.l0).i);
        creativeMobEvent.appendParam("content_source", ((AvAlbumModel) aLambdaS7S0120000_16.l0).g);
        creativeMobEvent.appendParam("is_enter_preview", aLambdaS7S0120000_16.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_blocked_by_limit", aLambdaS7S0120000_16.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0120000_16 aLambdaS7S0120000_16, Object obj) {
        String shootWay;
        String str;
        String str2;
        String str3;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C700350RSk c700350RSk = (C700350RSk) aLambdaS7S0120000_16.l0;
        ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZJ(c700350RSk.LJ, c700350RSk.LIZ).get(C694390R5m.class)).a;
        String enterFrom = null;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("creation_id", str);
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        if (aLambdaS7S0120000_16.z2) {
            str2 = "bluetooth";
        } else {
            str2 = "wire";
        }
        creativeMobEvent.appendParam("type", str2);
        if (aLambdaS7S0120000_16.z1) {
            str3 = "connected";
        } else {
            str3 = "disconnected";
        }
        creativeMobEvent.appendParam("to_status", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S0120000_16 aLambdaS7S0120000_16, Object obj) {
        C692300Qyv c692300QyvNA;
        InterfaceC688630Qt0 stickerRootApi = (InterfaceC688630Qt0) obj;
        Intrinsics.checkNotNullParameter(stickerRootApi, "stickerRootApi");
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent = (StoryBaseRecordChooseMusicComponent) aLambdaS7S0120000_16.l0;
        if (((InterfaceC684500QmL) storyBaseRecordChooseMusicComponent.n.getValue(storyBaseRecordChooseMusicComponent, StoryBaseRecordChooseMusicComponent.L[8])).pC() && !C0R1X.LIZ(stickerRootApi.getCurrentEffect(), false)) {
            ((StoryBaseRecordChooseMusicComponent) aLambdaS7S0120000_16.l0).G50(Boolean.TRUE, null, null, aLambdaS7S0120000_16.z1);
        } else {
            Object objLJII = ((StoryBaseRecordChooseMusicComponent) aLambdaS7S0120000_16.l0).b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
            if (interfaceC692890Qzs != null && (c692300QyvNA = interfaceC692890Qzs.nA()) != null && Intrinsics.areEqual(c692300QyvNA.getValue(), Boolean.TRUE)) {
                ((StoryBaseRecordChooseMusicComponent) aLambdaS7S0120000_16.l0).G50(Boolean.FALSE, null, null, aLambdaS7S0120000_16.z1);
            } else {
                ((StoryBaseRecordChooseMusicComponent) aLambdaS7S0120000_16.l0).G50(Boolean.valueOf(aLambdaS7S0120000_16.z2), null, null, aLambdaS7S0120000_16.z1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0120000_16(AvAlbumModel avAlbumModel, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = avAlbumModel;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0120000_16(C700350RSk c700350RSk, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c700350RSk;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0120000_16(StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyBaseRecordChooseMusicComponent;
        this.z1 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0120000_16(boolean z, boolean z2, FilterBean filterBean, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.z2 = z2;
        this.l0 = filterBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0120000_16(boolean z, boolean z2, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.z1 = z2;
        this.l0 = videoPublishEditModel;
    }
}
