package kotlin.jvm.internal;

import X.C1364960lVz;
import X.C1364980lW1;
import X.C1367840lad;
import X.C1367960lap;
import X.C1368140lb7;
import X.C1369390ld8;
import X.C1370950lfe;
import X.C1371030lfm;
import X.C1373200ljH;
import X.C1373270ljO;
import X.C1373500ljl;
import X.C1373580ljt;
import X.C1374960lm7;
import X.C1376110lny;
import X.C1380390lus;
import X.C1396220mKP;
import X.C1396230mKQ;
import X.C19339210eZ;
import X.C470410IQa;
import X.C556160Lkp;
import X.C693630R2o;
import X.C730400SeB;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.MediaListState;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS43S0001000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0001000_29(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        TextView desc = (TextView) obj;
        Intrinsics.checkNotNullParameter(desc, "desc");
        desc.setText(aLambdaS43S0001000_29.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        data.LJ = aLambdaS43S0001000_29.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C730400SeB it = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJI = aLambdaS43S0001000_29.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.height = aLambdaS43S0001000_29.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.height = aLambdaS43S0001000_29.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, 0, 0, false, aLambdaS43S0001000_29.i0, 0.0f, null, null, null, null, 16127);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, false, aLambdaS43S0001000_29.i0, 0, null, false, 0, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373200ljH setState = (C1373200ljH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373200ljH.LIZ(setState, false, 0, aLambdaS43S0001000_29.i0, null, false, 0, 247);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1374960lm7 setState = (C1374960lm7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374960lm7.LIZ(setState, null, null, null, null, null, Integer.valueOf(aLambdaS43S0001000_29.i0), null, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_cnt", aLambdaS43S0001000_29.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_cnt", aLambdaS43S0001000_29.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373580ljt setState = (C1373580ljt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373580ljt.LIZ(setState, false, false, aLambdaS43S0001000_29.i0, 0, null, false, false, null, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, 0, aLambdaS43S0001000_29.i0, false, 0, 0.0f, null, null, null, null, 16319);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396220mKP.LIZ(setState, null, null, null, null, null, 0, aLambdaS43S0001000_29.i0, null, null, false, false, null, 32703);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1396220mKP setState = (C1396220mKP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396220mKP.LIZ(setState, null, null, null, null, null, aLambdaS43S0001000_29.i0, 0, null, null, false, false, null, 32735);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, null, new C693630R2o(Integer.valueOf(aLambdaS43S0001000_29.i0)), null, null, null, null, 495);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1371030lfm setState = (C1371030lfm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1371030lfm.LIZ(setState, null, null, new C693630R2o(Integer.valueOf(aLambdaS43S0001000_29.i0)), null, null, null, null, 495);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1396230mKQ setState = (C1396230mKQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1396230mKQ.LIZ(setState, null, null, null, null, null, aLambdaS43S0001000_29.i0, 0, false, 0, 0.0f, null, null, null, null, 16351);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, aLambdaS43S0001000_29.i0, 0, null, false, 0, 0, false, false, 1019);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, 0, 0, null, false, 0, aLambdaS43S0001000_29.i0, false, false, 895);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, 0, aLambdaS43S0001000_29.i0, null, false, 0, 0, false, false, 1015);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373500ljl setState = (C1373500ljl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373500ljl.LIZ(setState, false, false, 0, 0, null, false, aLambdaS43S0001000_29.i0, 0, false, false, 959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1368140lb7 setState = (C1368140lb7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1368140lb7.LIZ(setState, false, Integer.valueOf(aLambdaS43S0001000_29.i0), null, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C470410IQa setState = (C470410IQa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS43S0001000_29.i0;
        setState.getClass();
        return new C470410IQa(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, aLambdaS43S0001000_29.i0, null, false, 0, 1983);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, aLambdaS43S0001000_29.i0, 0, null, false, 0, 2015);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, 0, aLambdaS43S0001000_29.i0, null, false, 0, 1983);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, false, false, false, false, aLambdaS43S0001000_29.i0, 0, null, false, 0, 2015);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (ActivityStack.getValidTopActivity() instanceof MemoriesListActivity) {
            str = "inside_gridview";
        } else {
            str = "inside_player";
        }
        creativeMobEvent.appendParam("position", str);
        creativeMobEvent.appendParam("total_pic_cnt", MemoriesDataCenter.LIZLLL(null).size());
        creativeMobEvent.appendParam("duration", aLambdaS43S0001000_29.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367960lap.LIZ(setState, null, null, null, null, null, null, null, null, null, null, false, aLambdaS43S0001000_29.i0, null, null, 458751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, null, null, null, null, null, null, null, null, null, new C693630R2o(Integer.valueOf(aLambdaS43S0001000_29.i0)), 3071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, aLambdaS43S0001000_29.i0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, null, null, null, false, 134217726);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, aLambdaS43S0001000_29.i0, 0.0f, null, null, null, null, null, 130047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1369390ld8 setState = (C1369390ld8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1369390ld8.LIZ(setState, null, null, null, null, null, null, null, null, null, null, new UIEvent(Integer.valueOf(aLambdaS43S0001000_29.i0)), null, null, null, null, null, 130047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, new UIEvent(Integer.valueOf(aLambdaS43S0001000_29.i0)), null, null, null, null, null, null, null, null, 4091);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        User user = (User) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        IUserService iUserService = C556160Lkp.LIZ;
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        String secUid = user.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        return iUserService.LJIILIIL(new C19339210eZ(uid, secUid, aLambdaS43S0001000_29.i0, 3, "MoreSelectManager"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        MediaListState setState = (MediaListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.previewOn, setState.stateEvent, setState.navigationEvent, new JediIntEvent(aLambdaS43S0001000_29.i0), setState.showStatus, setState.albumDeleted, setState.exitManageMode, setState.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1364980lW1 setState = (C1364980lW1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<C1364960lVz> list = setState.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1364960lVz c1364960lVz : list) {
            int i = c1364960lVz.LIZ;
            int[] noticeGroupArray = c1364960lVz.LIZIZ;
            String title = c1364960lVz.LIZJ;
            boolean z = c1364960lVz.LIZLLL;
            Intrinsics.checkNotNullParameter(noticeGroupArray, "noticeGroupArray");
            Intrinsics.checkNotNullParameter(title, "title");
            arrayList.add(new C1364960lVz(i, -1, title, z, noticeGroupArray));
        }
        return new C1364980lW1(arrayList, aLambdaS43S0001000_29.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, null, new UIEvent(Integer.valueOf(aLambdaS43S0001000_29.i0)), false, null, null, null, null, null, null, false, 134184959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        C1376110lny setState = (C1376110lny) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1376110lny.LIZ(setState, 0, null, null, null, null, null, null, null, null, false, false, null, null, null, new UIEvent(Integer.valueOf(aLambdaS43S0001000_29.i0)), null, false, null, null, null, null, null, null, false, 134201343);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS43S0001000_29 aLambdaS43S0001000_29, Object obj) {
        DraftTransState setState = (DraftTransState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.finish, new JediIntEvent(aLambdaS43S0001000_29.i0), setState.dataSourceError, setState.toQRCodePage, setState.getIpError, setState.getSecUidError, setState.genSecretKeyError, setState.startSocketServerError, setState.qrCodeContentEncryptError, setState.genQrCodeError, setState.updateQrCode, setState.qrCodeTimeout, setState.connectSuccess, setState.toConnectPage, setState.toEnsurePage, setState.updateEnsureEnable, setState.allDraftMigrated, setState.toDoingPage, setState.transStatus, setState.transEnd, setState.notEnoughStorageSpace, setState.retryDraftTrans, setState.senderSocketError, setState.unavailableIpError, setState.receiverSocketTimeoutError, setState.tryAgainLaterDialog);
    }
}
