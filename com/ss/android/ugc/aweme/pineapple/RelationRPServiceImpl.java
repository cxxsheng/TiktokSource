package com.ss.android.ugc.aweme.pineapple;

import X.C1074300dxB;
import X.C1102370egS;
import X.C1149240fu3;
import X.C1157360g79;
import X.C1381380lwT;
import X.C19423810sD;
import X.C19424010sF;
import X.C1D91;
import X.C1D93;
import X.C2255211D8q;
import X.C2255231D8s;
import X.C412070Fz0;
import X.C784110Uic;
import X.InterfaceC2255241D8t;
import Y.AActionS587S0100000_24;
import Y.ACallableS434S0100000_48;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS458S0100000_25;
import Y.AFunctionS479S0100000_48;
import Y.AObjectS105S1100000_46;
import android.net.Uri;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.flower.packet.FlowerRedPacketButtonConfig;
import com.ss.android.ugc.aweme.pineapple.RPStorageRepo;
import com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class RelationRPServiceImpl implements InterfaceC2255241D8t {
    public static final RelationRPServiceImpl LIZ = new RelationRPServiceImpl();
    public static final PublishSubject<C1D93> LIZIZ;
    public static long LIZJ;

    static {
        PublishSubject<C1D93> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
    }

    @Override // X.InterfaceC2255241D8t
    public final boolean LJFF() {
        List<String> downgradeSceneList = RPBtnSettings.LIZ().getDowngradeSceneList();
        if ("ug_guide".length() == 0 || downgradeSceneList == null || downgradeSceneList.isEmpty() || !downgradeSceneList.contains("ug_guide")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2255241D8t
    public final boolean LJI() {
        Object settingsByKey;
        ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
        Object obj = null;
        if (settingsService != null) {
            settingsByKey = settingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "data.activity_info.friend_redpacket.activity_common.canshow");
        } else {
            settingsByKey = null;
        }
        if (settingsByKey instanceof Boolean) {
            obj = settingsByKey;
        }
        return !Intrinsics.areEqual(obj, Boolean.FALSE);
    }

    @Override // X.InterfaceC2255241D8t
    public final boolean LJIIZILJ(Aweme aweme) {
        if (aweme == null || aweme.videoRedPacketInfo == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2255241D8t
    public final C1D93 LJ(C19423810sD config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Aweme aweme = config.LIZ;
        String aid = null;
        if (LIZ.LJIIZILJ(aweme) && AccountProxyService.userService().isLogin()) {
            if (!C412070Fz0.LIZIZ(RPStorageRepo.LIZIZ())) {
                return null;
            }
            return C2255231D8s.LIZ(aweme);
        }
        C1D93 c1d93 = new C1D93();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        c1d93.LIZ = aid;
        c1d93.LIZIZ = -1;
        return c1d93;
    }

    @Override // X.InterfaceC2255241D8t
    public final void LJIIIIZZ(Aweme aweme) {
        if (aweme != null && aweme.getAuthor() == null && LJIIZILJ(aweme) && RPBtnSettings.LIZ().getNeedBackupUserAfterPublish() && AccountProxyService.userService().isLogin()) {
            aweme.setAuthor(AccountProxyService.userService().getCurUser());
            C1102370egS.LIZ("published aweme author is null, back up with current user");
        }
    }

    @Override // X.InterfaceC2255241D8t
    public final boolean LJIIIZ(Aweme aweme) {
        TCVideoRedPacketStruct tCVideoRedPacketStruct;
        if (aweme == null || !AccountProxyService.userService().isLogin() || !LJIIZILJ(aweme) || (tCVideoRedPacketStruct = aweme.videoRedPacketInfo) == null || !tCVideoRedPacketStruct.isVisible || !RPBtnSettings.LIZ().isEnable() || !C1381380lwT.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2255241D8t
    public final Observable<C1D93> LJIIJ(C1D91 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        PublishSubject<C1D93> publishSubject = LIZIZ;
        final ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(config, 304);
        Observable<C1D93> observableDoOnSubscribe = publishSubject.filter(new Predicate(aLambdaS932S0100000_48) { // from class: X.1D90
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS932S0100000_48, "function");
                this.a = aLambdaS932S0100000_48;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(config, 305), 71));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    @Override // X.InterfaceC2255241D8t
    public final RPType LJIIL(Aweme aweme) {
        String authorUid;
        if (LJIIZILJ(aweme)) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (Intrinsics.areEqual(curUserId, authorUid)) {
                return RPType.RPM;
            }
            return RPType.RP;
        }
        return RPType.NIL;
    }

    @Override // X.InterfaceC2255241D8t
    public final boolean LJIILIIL(Aweme aweme) {
        int i;
        if (LIZ.LJIIZILJ(aweme) && AccountProxyService.userService().isLogin()) {
            FlowerRedPacketButtonConfig flowerRedPacketButtonConfigLIZ = RPBtnSettings.LIZ();
            if (flowerRedPacketButtonConfigLIZ.isPrivateVideoShouldAutoOpen() || !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                TCVideoRedPacketStruct tCVideoRedPacketStruct = aweme.videoRedPacketInfo;
                if (tCVideoRedPacketStruct != null) {
                    i = tCVideoRedPacketStruct.videoRedPacketType;
                } else {
                    i = Integer.MIN_VALUE;
                }
                List<Integer> autoOpenPacketTypeList = flowerRedPacketButtonConfigLIZ.getAutoOpenPacketTypeList();
                if (autoOpenPacketTypeList != null && !autoOpenPacketTypeList.isEmpty() && autoOpenPacketTypeList.contains(Integer.valueOf(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2255241D8t
    public final Observable<C1D93> LIZJ(C19423810sD config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Aweme aweme = config.LIZ;
        if (LIZ.LJIIZILJ(aweme) && AccountProxyService.userService().isLogin()) {
            Observable observableFromCallable = Observable.fromCallable(new ACallableS434S0100000_48(aweme, 15));
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            if (C412070Fz0.LIZIZ(RPStorageRepo.LIZIZ())) {
                Observable<C1D93> observableObserveOn = observableFromCallable.observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                return observableObserveOn;
            }
            Observable<C1D93> observableObserveOn2 = Observable.fromCallable(new Callable() { // from class: X.1D8w
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    RPStorageRepo.LIZIZ().LIZJ();
                    return Unit.INSTANCE;
                }
            }).flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS913S0100000_29(observableFromCallable, (Observable<C1D93>) 459), 24)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
            return observableObserveOn2;
        }
        Observable<C1D93> observableObserveOn3 = Observable.fromCallable(new ACallableS434S0100000_48(aweme, 14)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
        return observableObserveOn3;
    }

    @Override // X.InterfaceC2255241D8t
    public final Disposable LJII(final C2255211D8q config) {
        String aid;
        String str;
        int i;
        Object obj;
        Observable<RPStatusResp> observableSubscribeOn;
        Observable observableDoOnSubscribe;
        String str2;
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open Config ");
        Aweme aweme = config.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1102370egS.LIZIZ(StringBuilderCache.release(sb));
        if (!RPServiceHelper.LIZ(config) || !C1381380lwT.LIZ() || !AccountProxyService.userService().isLogin()) {
            return null;
        }
        if (!NetworkUtils.isNetworkAvailable(config.LIZ)) {
            if (config.LJ) {
                DuxToast.showText(config.LIZ, R.string.__res_0x7f1184bb);
            }
            return null;
        }
        String str3 = "";
        C1149240fu3.LJFF("");
        C19424010sF.LIZ = SystemClock.currentThreadTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Aweme aweme2 = config.LIZIZ;
        if (aweme2 == null) {
            observableDoOnSubscribe = Observable.error(new RuntimeException("aweme empty"));
            Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "error(...)");
        } else {
            Lazy lazy = RPApiRepo.LIZ;
            boolean z = config.LJII;
            TCVideoRedPacketStruct tCVideoRedPacketStruct = aweme2.videoRedPacketInfo;
            if (tCVideoRedPacketStruct == null || (str = tCVideoRedPacketStruct.videoRedPacketId) == null) {
                str = "";
            }
            int i2 = 0;
            boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, "_mg", false, 2, null);
            Pair[] pairArr = new Pair[9];
            String aid2 = aweme2.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            pairArr[0] = TuplesKt.to("aweme_id", aid2);
            String authorUid = aweme2.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            pairArr[1] = TuplesKt.to("author_user_id", authorUid);
            String secAuthorUid = aweme2.getSecAuthorUid();
            if (secAuthorUid == null) {
                secAuthorUid = "";
            }
            pairArr[2] = TuplesKt.to("sec_author_user_id", secAuthorUid);
            if (tCVideoRedPacketStruct != null && (str2 = tCVideoRedPacketStruct.videoRedPacketId) != null) {
                str3 = str2;
            }
            pairArr[3] = TuplesKt.to("video_red_packet_id", str3);
            if (tCVideoRedPacketStruct != null) {
                i = tCVideoRedPacketStruct.videoRedPacketType;
            } else {
                i = 0;
            }
            pairArr[4] = TuplesKt.to("video_red_packet_type", String.valueOf(i));
            if (tCVideoRedPacketStruct != null) {
                i2 = tCVideoRedPacketStruct.scope;
            }
            pairArr[5] = TuplesKt.to("scope", String.valueOf(i2));
            String str4 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[6] = TuplesKt.to("auto_open", obj);
            pairArr[7] = TuplesKt.to("rp_biz_kind", RPType4FE.RP.toString());
            if (zEndsWith$default) {
                str4 = "0";
            }
            pairArr[8] = TuplesKt.to("rp_wallet_type", str4);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (zEndsWith$default) {
                observableSubscribeOn = ((RPApi) RPApiRepo.LIZIZ.getValue()).queryPacketStatus(mapMutableMapOf).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNull(observableSubscribeOn);
            } else {
                observableSubscribeOn = ((RPApi) RPApiRepo.LIZ.getValue()).queryPacketStatus(mapMutableMapOf).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNull(observableSubscribeOn);
            }
            Observable observableFlatMap = observableSubscribeOn.flatMap(new AFunctionS458S0100000_25(new ALambdaS909S0100000_25(config, 152), 10));
            long openTimeOut = RPBtnSettings.LIZ().getOpenTimeOut();
            if (openTimeOut > 0) {
                observableFlatMap = observableFlatMap.timeout(openTimeOut, TimeUnit.MILLISECONDS);
            }
            observableDoOnSubscribe = observableFlatMap.observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(config, aweme2, 85), 71)).doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(config, aweme2, 86), 71)).doOnSubscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS909S0100000_25(aweme2, 153), 71));
            Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        }
        return observableDoOnSubscribe.observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(objectRef, (Ref.ObjectRef<C1074300dxB>) config, (C2255211D8q) 87), 71)).doFinally(new AActionS587S0100000_24(objectRef, 3)).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<RPStatusResp, Unit>() { // from class: com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl$openRedPacket$3
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:100:0x00f8 A[EDGE_INSN: B:100:0x00f8->B:47:0x00f8 BREAK  A[LOOP:1: B:44:0x00cf->B:46:0x00dc], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00dc A[LOOP:1: B:44:0x00cf->B:46:0x00dc, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x010a  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0154  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0164  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0188  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x020a  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x022d  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.pineapple.RPStatusResp r17) {
                /*
                    Method dump skipped, instructions count: 574
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl$openRedPacket$3.invoke(java.lang.Object):java.lang.Object");
            }
        }, 71), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(499), 71));
    }

    public static void LJIILJJIL(C2255211D8q c2255211D8q, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open redpacket dialog failed, ");
        sb.append(str);
        sb.append(", enter_from=");
        sb.append(c2255211D8q.LIZJ);
        sb.append(", isAuto=");
        sb.append(c2255211D8q.LJFF);
        C1102370egS.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2255241D8t
    public final boolean LJIIJJI(Aweme aweme, String str) {
        List<String> blackListEventType;
        if (LJIIIZ(aweme) && (str == null || StringsKt__StringsKt.isBlank(str) || (blackListEventType = RPBtnSettings.LIZ().getBlackListEventType()) == null || !blackListEventType.contains(str))) {
            C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
            if (!BottomActionReverseConfig.LIZIZ(aweme, 3, str, null)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2255241D8t
    public final Observable<String> LIZLLL(Aweme aweme, final String schema) {
        String str;
        Observable observableJust;
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String strLIZJ = RPServiceHelper.LIZJ(aweme);
        InteractStickerStruct interactStickerStructLJFF = RPServiceHelper.LJFF(aweme);
        if (interactStickerStructLJFF != null && (flashMobInfoStruct = interactStickerStructLJFF.flashMobInfo) != null) {
            str = flashMobInfoStruct.creatorAwemeId;
        } else {
            str = null;
        }
        if (strLIZJ != null && strLIZJ.length() > 0) {
            C1102370egS.LIZ("getOriginAweme, is qa packet");
            observableJust = RPServiceHelper.LJ(strLIZJ, true);
        } else if (str != null && str.length() > 0) {
            C1102370egS.LIZ("getOriginAweme, is flash packet");
            observableJust = RPServiceHelper.LJ(str, false);
        } else {
            C1102370egS.LIZ("getOriginAweme, no aid");
            observableJust = Observable.just(new Triple(null, null, null));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        Observable<String> map = observableJust.map(new AFunctionS458S0100000_25(new Function1<Triple<? extends String, ? extends Aweme, ? extends Boolean>, String>() { // from class: com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl$tryAppendAnswerRPSchemaParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Triple<? extends String, ? extends Aweme, ? extends Boolean> triple) {
                Triple<? extends String, ? extends Aweme, ? extends Boolean> triple2 = triple;
                Intrinsics.checkNotNullParameter(triple2, "triple");
                StringBuilder sb = new StringBuilder(schema);
                if (StringUtilsKt.isNonNullOrEmpty(triple2.getFirst())) {
                    for (Map.Entry entry : ((LinkedHashMap) RPServiceHelper.LIZIZ(triple2.getSecond(), null, "homepage_familiar", true)).entrySet()) {
                        StringsKt.append(sb, "&", entry.getKey(), "=", entry.getValue());
                    }
                }
                return sb.toString();
            }
        }, 10));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static void LJIILL(C2255211D8q c2255211D8q, String str, Integer num) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String aid = null;
        if (Intrinsics.areEqual(ExtKt.safeGetQueryParameter(uri, "need_follow"), ProfileManager.VERSION)) {
            C19424010sF.LIZIZ(null, "show");
        }
        boolean z = c2255211D8q.LJFF;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        long j = C19424010sF.LIZ;
        if (j >= 0) {
            C19424010sF.LIZ = -1L;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_publish_open", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentThreadTimeMillis - j);
            eventMapBuilderNewBuilder.appendParam("recv_status", num);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pineapple_rp_monitor_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pineapple.RPMob", "com.ss.android.ugc.aweme.pineapple.RPMob", "monitorShowDurationEvent", "(ZJLjava/lang/Integer;)V", "0");
        }
        Aweme aweme = c2255211D8q.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordPacketHasOpened ");
        sb.append(aid);
        C1102370egS.LIZIZ(StringBuilderCache.release(sb));
        ((C412070Fz0) RPStorageRepo.LIZJ.getValue()).LJ(1, aid);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onOpenSchemaSuccess, schema: ");
        sb2.append(str);
        C1102370egS.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC2255241D8t
    public final void LIZ(final FragmentActivity fragmentActivity, Aweme aweme, String str) {
        int i;
        String str2;
        if (fragmentActivity != null && LJIIZILJ(aweme) && AccountProxyService.userService().isLogin()) {
            FlowerRedPacketButtonConfig flowerRedPacketButtonConfigLIZ = RPBtnSettings.LIZ();
            if (!flowerRedPacketButtonConfigLIZ.isPrivateVideoShouldAutoOpen() && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("directOpenRedPacketAfterPublish ");
                sb.append(aweme.getAid());
                sb.append(", private video, skip");
                C1102370egS.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (LIZJ > 0 && flowerRedPacketButtonConfigLIZ.getPublishOpenInterval() > 0 && Math.abs(jElapsedRealtime - LIZJ) < flowerRedPacketButtonConfigLIZ.getPublishOpenInterval()) {
                C1102370egS.LIZ("published aweme open duplicate, skip");
                return;
            }
            LIZJ = jElapsedRealtime;
            TCVideoRedPacketStruct tCVideoRedPacketStruct = aweme.videoRedPacketInfo;
            if (tCVideoRedPacketStruct != null) {
                i = tCVideoRedPacketStruct.videoRedPacketType;
            } else {
                i = Integer.MIN_VALUE;
            }
            List<Integer> toastPacketTypeList = flowerRedPacketButtonConfigLIZ.getToastPacketTypeList();
            final String toastMsg = flowerRedPacketButtonConfigLIZ.getToastMsg();
            if (StringUtilsKt.isNonNullOrEmpty(toastMsg) && toastPacketTypeList != null && toastPacketTypeList.contains(Integer.valueOf(i))) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07ht
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxToast.showText(fragmentActivity, toastMsg);
                    }
                });
            }
            List<Integer> autoOpenPacketTypeList = flowerRedPacketButtonConfigLIZ.getAutoOpenPacketTypeList();
            if (autoOpenPacketTypeList != null && !autoOpenPacketTypeList.isEmpty() && autoOpenPacketTypeList.contains(Integer.valueOf(i))) {
                if (StringUtilsKt.isNonNullOrEmpty(aweme.getAuthorUid()) && !Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                    C1102370egS.LIZ("published aweme open failed, authorUid not match current user");
                    return;
                }
                int autoOpenDialogType = flowerRedPacketButtonConfigLIZ.getAutoOpenDialogType();
                if (autoOpenDialogType == 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("directOpenRedPacketAfterPublish ");
                    sb2.append(aweme.getAid());
                    sb2.append(",force not show, skip");
                    C1102370egS.LIZIZ(StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("directOpenRedPacketAfterPublish ");
                sb3.append(aweme.getAid());
                C1102370egS.LIZIZ(StringBuilderCache.release(sb3));
                final C2255211D8q c2255211D8q = new C2255211D8q(fragmentActivity, aweme);
                c2255211D8q.LIZLLL = fragmentActivity;
                c2255211D8q.LJ = false;
                c2255211D8q.LJFF = true;
                c2255211D8q.LJI = str;
                c2255211D8q.LIZJ = "homepage_familiar";
                c2255211D8q.LIZ("shoot_enter_from", "sf_video_redpacket_to_publish");
                if (autoOpenDialogType == 0 && (str2 = c2255211D8q.LJI) != null && !StringsKt__StringsKt.isBlank(str2)) {
                    LJIILJJIL(c2255211D8q, "response schema is not empty");
                    return;
                } else {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1D8z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RelationRPServiceImpl.LIZ.LJII(c2255211D8q);
                        }
                    });
                    return;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("directOpenRedPacketAfterPublish ");
            sb4.append(aweme.getAid());
            sb4.append(",packet type ");
            sb4.append(i);
            sb4.append(" not match, skip");
            C1102370egS.LIZIZ(StringBuilderCache.release(sb4));
        }
    }

    @Override // X.InterfaceC2255241D8t
    public final void LIZIZ(FragmentActivity activity, Aweme aweme, String schema, AObjectS105S1100000_46 aObjectS105S1100000_46) {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String strLIZJ = RPServiceHelper.LIZJ(aweme);
        InteractStickerStruct interactStickerStructLJFF = RPServiceHelper.LJFF(aweme);
        if (interactStickerStructLJFF != null && (flashMobInfoStruct = interactStickerStructLJFF.flashMobInfo) != null) {
            str = flashMobInfoStruct.creatorAwemeId;
        } else {
            str = null;
        }
        if ((strLIZJ == null || strLIZJ.length() == 0) && (str == null || str.length() == 0)) {
            C1102370egS.LIZ("checkIfAppendRPSchemaParams noAppend");
            aObjectS105S1100000_46.invoke();
        } else {
            LIZLLL(aweme, schema).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(activity, 303), 71), new AConsumerS135S0100000_48((Function1) new ALambdaS909S0100000_25(aObjectS105S1100000_46, (Function0<Unit>) 150), 71));
        }
    }
}
