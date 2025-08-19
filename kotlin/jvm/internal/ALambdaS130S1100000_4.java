package kotlin.jvm.internal;

import X.AbstractC2342608zt;
import X.AnonymousClass0944;
import X.C092P;
import X.C095D;
import X.C09EO;
import X.C09F3;
import X.C0HHR;
import X.C1320740kMf;
import X.C1BNP;
import X.C1G59;
import X.C2207811BMi;
import X.C2264901De9;
import X.C2311508us;
import X.C2331708y8;
import X.C2332108yC;
import X.C2342508zs;
import X.C2342708zu;
import X.C2342908zw;
import X.C2343008zx;
import X.C817760Vvn;
import Y.ACallableS1S1100000_4;
import Y.AConsumerS92S0100000_4;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.SVLandscapeCastPlayIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoColouringPresenter$fillColor$1$1;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ALambdaS130S1100000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(C2331708y8 c2331708y8, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2331708y8;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(AbstractC2342608zt abstractC2342608zt, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC2342608zt;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(PaidLVideoVideoModel paidLVideoVideoModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = paidLVideoVideoModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(GroupSessionInfo groupSessionInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupSessionInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(String str, C2311508us c2311508us, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c2311508us;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(String str, C1320740kMf c1320740kMf, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1320740kMf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1100000_4(String str, String str2, Consumer<Throwable> consumer) {
        super(1);
        this.$t = consumer;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1100000_4(String str, String str2, List<String> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1100000_4(String str, String str2, Continuation<? super UploadAIGCConfig> continuation) {
        super(1);
        this.$t = continuation;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1100000_4(String str, String str2, Ref.ObjectRef<JSONObject> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(StringBuilder sb, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = sb;
        this.s0 = str;
    }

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        String str = (String) obj;
        DuxTextView duxTextView = (DuxTextView) aLambdaS130S1100000_4.l1;
        if (str == null) {
            str = aLambdaS130S1100000_4.s0;
        }
        duxTextView.setText(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        String str = (String) obj;
        DuxTextView duxTextView = (DuxTextView) aLambdaS130S1100000_4.l1;
        if (str == null) {
            str = aLambdaS130S1100000_4.s0;
        }
        duxTextView.setText(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, org.json.JSONObject] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        ?? plugin = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (Intrinsics.areEqual(aLambdaS130S1100000_4.s0, plugin.optString("name"))) {
            ((Ref.ObjectRef) aLambdaS130S1100000_4.l1).element = plugin;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS130S1100000_4.l1);
        creativeMobEvent.appendParam("to_status", aLambdaS130S1100000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C09F3 c09f3 = (C09F3) aLambdaS130S1100000_4.l1;
        if (!c09f3.b) {
            BuildersKt__Builders_commonKt.launch$default(c09f3, null, null, new OVideoColouringPresenter$fillColor$1$1(it, c09f3, aLambdaS130S1100000_4.s0, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS130S1100000_4.l1);
        creativeMobEvent.appendParam("status", aLambdaS130S1100000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS130S1100000_4.l1);
        creativeMobEvent.appendParam("scene_type", aLambdaS130S1100000_4.s0);
        AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, (AvAlbumModel) aLambdaS130S1100000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        ((PaidLVideoVideoModel) aLambdaS130S1100000_4.l1).b = false;
        C09EO c09eoLIZ = ((C095D) obj).LIZ();
        if (c09eoLIZ != null) {
            String str = aLambdaS130S1100000_4.s0;
            PaidLVideoVideoModel paidLVideoVideoModel = (PaidLVideoVideoModel) aLambdaS130S1100000_4.l1;
            c09eoLIZ.LIZ = str;
            paidLVideoVideoModel.d.postValue(c09eoLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Pair oldList = (Pair) obj;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        StringBuilder sb = (StringBuilder) aLambdaS130S1100000_4.l1;
        String str = aLambdaS130S1100000_4.s0;
        List list = (List) oldList.getFirst();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IMUserRepository.LJJJJIZL(string, str, "user_info", (String) oldList.getSecond(), list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUserRepository.LJJJJIZL(((UserRequestParam) aLambdaS130S1100000_4.l1).LJ, aLambdaS130S1100000_4.s0, "profile_scene", iMUser.getOwnerSecUid(), CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUserRepository.LJJJJIZL(((UserRequestParam) aLambdaS130S1100000_4.l1).LJ, aLambdaS130S1100000_4.s0, "profile_scene", iMUser.getOwnerSecUid(), CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Pair oldList = (Pair) obj;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        UserRequestParam userRequestParam = (UserRequestParam) aLambdaS130S1100000_4.l1;
        IMUserRepository.LJJJJIZL(userRequestParam.LJ, aLambdaS130S1100000_4.s0, "user_info", (String) oldList.getSecond(), (List) oldList.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Pair oldList = (Pair) obj;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        UserRequestParam userRequestParam = (UserRequestParam) aLambdaS130S1100000_4.l1;
        IMUserRepository.LJJJJIZL(userRequestParam.LJ, aLambdaS130S1100000_4.s0, "user_info", (String) oldList.getSecond(), (List) oldList.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Pair oldList = (Pair) obj;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        UserRequestParam userRequestParam = (UserRequestParam) aLambdaS130S1100000_4.l1;
        IMUserRepository.LJJJJIZL(userRequestParam.LJ, aLambdaS130S1100000_4.s0, "user_info", (String) oldList.getSecond(), (List) oldList.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Pair oldList = (Pair) obj;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        UserRequestParam userRequestParam = (UserRequestParam) aLambdaS130S1100000_4.l1;
        IMUserRepository.LJJJJIZL(userRequestParam.LJ, aLambdaS130S1100000_4.s0, "user_info", (String) oldList.getSecond(), (List) oldList.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUserRepository.LJJJJIZL(((UserRequestParam) aLambdaS130S1100000_4.l1).LJ, aLambdaS130S1100000_4.s0, "profile_scene", iMUser.getOwnerSecUid(), CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUserRepository.LJJJJIZL(((UserRequestParam) aLambdaS130S1100000_4.l1).LJ, aLambdaS130S1100000_4.s0, "profile_scene", iMUser.getOwnerSecUid(), CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        if (((C2264901De9) obj) == null) {
            ((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).getView().setVisibility(8);
        }
        if (((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).f.LJIIL(aLambdaS130S1100000_4.s0)) {
            ((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).getView().setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        AlbumInfoStruct albumInfoStruct;
        AnonymousClass0944 longVideoInfoParams = (AnonymousClass0944) obj;
        Intrinsics.checkNotNullParameter(longVideoInfoParams, "longVideoInfoParams");
        LVideoBriefStruct lVideoBriefStruct = longVideoInfoParams.a;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.albumId != null) {
            C092P.LIZ(aLambdaS130S1100000_4.s0, longVideoInfoParams);
            ((OEpisodePanelPresenter) aLambdaS130S1100000_4.l1).LLJZ().D.postValue(longVideoInfoParams);
            ((OEpisodePanelPresenter) aLambdaS130S1100000_4.l1).hideLoading();
        } else {
            ((OEpisodePanelPresenter) aLambdaS130S1100000_4.l1).LLLIL();
            ((OEpisodePanelPresenter) aLambdaS130S1100000_4.l1).hideLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        String str;
        AlbumInfoStruct albumInfoStruct;
        AnonymousClass0944 longVideoInfoParams = (AnonymousClass0944) obj;
        Intrinsics.checkNotNullParameter(longVideoInfoParams, "longVideoInfoParams");
        LVideoBriefStruct lVideoBriefStruct = longVideoInfoParams.a;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            str = albumInfoStruct.albumId;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            C092P.LIZ(aLambdaS130S1100000_4.s0, longVideoInfoParams);
            ((C2311508us) aLambdaS130S1100000_4.l1).LLJZ().D.postValue(longVideoInfoParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((PlayletPageAppWidgetGuideHolder) aLambdaS130S1100000_4.l1).LJII = zBooleanValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadCheck: enterFrom=");
        sb.append(aLambdaS130S1100000_4.s0);
        sb.append(", result=");
        sb.append(zBooleanValue);
        ALog.i("PlayletPageAppWidgetGuideHolder", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS130S1100000_4.s0);
        creativeMobEvent.appendParam("tag_list", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS130S1100000_4.l1, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            ((C2331708y8) aLambdaS130S1100000_4.l1).LIZ.put(aLambdaS130S1100000_4.s0, Boolean.FALSE);
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel check task. uiType:");
            sb.append(aLambdaS130S1100000_4.s0);
            c2207811BMi.LIZLLL("BottomTabBadgeAntiBurnCheck", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        if (((Throwable) obj) instanceof CancellationException) {
            ((C2332108yC) aLambdaS130S1100000_4.l1).LIZ.put(aLambdaS130S1100000_4.s0, Boolean.FALSE);
            C1BNP c1bnp = C1BNP.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel check task. badgeType:");
            sb.append(aLambdaS130S1100000_4.s0);
            c1bnp.LIZLLL("TopTabAntiBurnManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        DmtTextView it = (DmtTextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(aLambdaS130S1100000_4.s0);
        it.setVisibility(0);
        it.setTypeface(Typeface.defaultFromStyle(0));
        it.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((C1320740kMf) aLambdaS130S1100000_4.l1).getQContext().context(), R.color.Secondary));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Throwable result = (Throwable) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAuthKey failed ");
        sb.append(aLambdaS130S1100000_4.s0);
        sb.append(' ');
        sb.append(result.getMessage());
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
        Continuation continuation = (Continuation) aLambdaS130S1100000_4.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAuthKey failed ");
        sb2.append(aLambdaS130S1100000_4.s0);
        sb2.append(' ');
        sb2.append(result.getMessage());
        Object objCreateFailure = ResultKt.createFailure(new IllegalStateException(StringBuilderCache.release(sb2)));
        Result.m1866constructorimpl(objCreateFailure);
        continuation.resumeWith(objCreateFailure);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ((GroupSessionInfo) aLambdaS130S1100000_4.l1).getGroupOwner().postValue(iMUser);
        }
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS1S1100000_4((GroupSessionInfo) aLambdaS130S1100000_4.l1, aLambdaS130S1100000_4.s0, 4)).subscribeOn(ImThreadManager.LIZLLL()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4((GroupSessionInfo) aLambdaS130S1100000_4.l1, 287), 18), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(365), 18)), "subscribe(...)");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) throws JSONException {
        Object message;
        C2343008zx monitorEvent = (C2343008zx) obj;
        Intrinsics.checkNotNullParameter(monitorEvent, "$this$monitorEvent");
        AbstractC2342608zt abstractC2342608zt = (AbstractC2342608zt) aLambdaS130S1100000_4.l1;
        abstractC2342608zt.getClass();
        monitorEvent.LIZ(Integer.valueOf(abstractC2342608zt instanceof C2342708zu ? 1 : 0), "is_success");
        monitorEvent.LIZ(aLambdaS130S1100000_4.s0, "from");
        AbstractC2342608zt abstractC2342608zt2 = (AbstractC2342608zt) aLambdaS130S1100000_4.l1;
        if (abstractC2342608zt2 instanceof C2342708zu) {
            monitorEvent.LIZIZ(Long.valueOf(((C2342708zu) abstractC2342608zt2).LIZJ), "cost_time");
            monitorEvent.LIZIZ(Integer.valueOf(((C2342708zu) ((AbstractC2342608zt) aLambdaS130S1100000_4.l1)).LIZIZ), "list_size");
        } else if (abstractC2342608zt2 instanceof C2342508zs) {
            Throwable th = ((C2342508zs) abstractC2342608zt2).LIZIZ;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            monitorEvent.LIZ(message, PushMessageHelper.ERROR_MESSAGE);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) throws JSONException {
        String message;
        C2342908zw mob = (C2342908zw) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        AbstractC2342608zt abstractC2342608zt = (AbstractC2342608zt) aLambdaS130S1100000_4.l1;
        abstractC2342608zt.getClass();
        mob.LIZ(Integer.valueOf(abstractC2342608zt instanceof C2342708zu ? 1 : 0), "is_success");
        mob.LIZIZ("from", aLambdaS130S1100000_4.s0);
        AbstractC2342608zt abstractC2342608zt2 = (AbstractC2342608zt) aLambdaS130S1100000_4.l1;
        if (abstractC2342608zt2 instanceof C2342708zu) {
            mob.LIZ(Long.valueOf(((C2342708zu) abstractC2342608zt2).LIZJ), "cost_time");
            mob.LIZ(Integer.valueOf(((C2342708zu) ((AbstractC2342608zt) aLambdaS130S1100000_4.l1)).LIZIZ), "list_size");
        } else if (abstractC2342608zt2 instanceof C2342508zs) {
            Throwable th = ((C2342508zs) abstractC2342608zt2).LIZIZ;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            mob.LIZIZ(PushMessageHelper.ERROR_MESSAGE, message);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ai mention from ");
        sb.append(aLambdaS130S1100000_4.s0);
        sb.append(" fail, e is ");
        sb.append(th);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        Consumer consumer = (Consumer) aLambdaS130S1100000_4.l1;
        if (consumer != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add ai mention from ");
            sb2.append(aLambdaS130S1100000_4.s0);
            sb2.append(" fail, e is ");
            sb2.append(th);
            consumer.accept(new Exception(StringBuilderCache.release(sb2)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS130S1100000_4 aLambdaS130S1100000_4, Object obj) {
        Integer num = (Integer) obj;
        if (((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).f.LJIIL(aLambdaS130S1100000_4.s0) && num != null) {
            if (num.intValue() == 1) {
                SVLandscapeCastPlayIconPresenter sVLandscapeCastPlayIconPresenter = (SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1;
                View view = sVLandscapeCastPlayIconPresenter.getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.image.DuxImageView");
                sVLandscapeCastPlayIconPresenter.LLL((DuxImageView) view, R.drawable.__res_0x7f084428);
                View view2 = ((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).getView();
                AhaUtil.Companion.getClass();
                C0HHR.LIZ(view2, C817760Vvn.LJFF(R.string.__res_0x7f11556a));
            } else if (num.intValue() == 2) {
                SVLandscapeCastPlayIconPresenter sVLandscapeCastPlayIconPresenter2 = (SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1;
                View view3 = sVLandscapeCastPlayIconPresenter2.getView();
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.dux.image.DuxImageView");
                sVLandscapeCastPlayIconPresenter2.LLL((DuxImageView) view3, R.drawable.__res_0x7f084429);
                View view4 = ((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).getView();
                AhaUtil.Companion.getClass();
                C0HHR.LIZ(view4, C817760Vvn.LJFF(R.string.__res_0x7f115579));
            } else if (num.intValue() == 0) {
                SVLandscapeCastPlayIconPresenter sVLandscapeCastPlayIconPresenter3 = (SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1;
                View view5 = sVLandscapeCastPlayIconPresenter3.getView();
                Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type com.bytedance.dux.image.DuxImageView");
                sVLandscapeCastPlayIconPresenter3.LLL((DuxImageView) view5, R.drawable.__res_0x7f084427);
                View view6 = ((SVLandscapeCastPlayIconPresenter) aLambdaS130S1100000_4.l1).getView();
                AhaUtil.Companion.getClass();
                C0HHR.LIZ(view6, C817760Vvn.LJFF(R.string.__res_0x7f11555d));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(C2332108yC c2332108yC, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2332108yC;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(OEpisodePanelPresenter oEpisodePanelPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = oEpisodePanelPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(DuxTextView duxTextView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = duxTextView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(SVLandscapeCastPlayIconPresenter sVLandscapeCastPlayIconPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = sVLandscapeCastPlayIconPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(AvAlbumModel avAlbumModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = avAlbumModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletPageAppWidgetGuideHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(UserRequestParam userRequestParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = userRequestParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1100000_4(C09F3 c09f3, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c09f3;
        this.s0 = str;
    }
}
