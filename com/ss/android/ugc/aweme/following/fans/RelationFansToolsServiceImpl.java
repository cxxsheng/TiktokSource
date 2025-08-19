package com.ss.android.ugc.aweme.following.fans;

import X.C01HP;
import X.C01HQ;
import X.C084100Dc;
import X.C0G0B;
import X.C194730110j;
import X.C419801dR;
import X.C429301ey;
import X.InterfaceC19407610pb;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.fans.FansToolsEntry;
import com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService;
import com.ss.android.ugc.aweme.following.fans.module.FansToolsPostActionModule;
import com.ss.android.ugc.aweme.following.fans.notice.FansToolUserFlowInfoApi;
import com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog;
import com.ss.android.ugc.aweme.following.settings.FansToolPublishedDialogContentSettings;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.AwardAccessStatus;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.HeatFlowInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class RelationFansToolsServiceImpl implements IRelationFansToolsService {
    public static volatile RelationFansToolsServiceImpl LIZ;

    public static RelationFansToolsServiceImpl LJIILL() {
        if (LIZ == null) {
            synchronized (RelationFansToolsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RelationFansToolsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final void LJIIJJI() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.110j] */
    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final C194730110j LJIIL() {
        return new InterfaceC19407610pb() { // from class: X.110j
            @Override // X.InterfaceC19407610pb
            public final /* synthetic */ boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC19407610pb
            public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.LIZJ(c19408410pj);
                    if (fragmentActivity != null) {
                        return new InterfaceC19408910po() { // from class: X.110i
                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                                return null;
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                            }

                            public static String LIZJ(C19408410pj c19408410pj2) {
                                if (c19408410pj2 == null) {
                                    return "";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(c19408410pj2.LIZIZ);
                                sb.append('-');
                                sb.append(c19408410pj2.LIZ);
                                return StringBuilderCache.release(sb);
                            }

                            public static void LJIIIIZZ(C19408410pj c19408410pj2) {
                                String str;
                                CardEntry cardEntry;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                                eventMapBuilderNewBuilder.appendParam("enter_method", "card");
                                if (c19408410pj2 != null && (cardEntry = c19408410pj2.LIZLLL) != null) {
                                    str = cardEntry.subtitle;
                                } else {
                                    str = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("info_type", str);
                                eventMapBuilderNewBuilder.appendParam("entrance_position", LIZJ(c19408410pj2));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_fanstong_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.fans.profile.FansToolProfileCardEventListener", "com.ss.android.ugc.aweme.following.fans.profile.FansToolProfileCardEventListener", "reportCardShow", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;)V", "0");
                            }

                            @Override // X.InterfaceC19408910po
                            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.LIZJ(c19408410pj2);
                                }
                            }

                            @Override // X.InterfaceC19408910po
                            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                                if (z) {
                                    LJIIIIZZ(c19408410pj2);
                                }
                            }

                            @Override // X.InterfaceC19408910po
                            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                                String str;
                                CardEntry cardEntry;
                                IRelationFansToolsService iRelationFansToolsService = C1301950jsM.LIZ;
                                FansToolsEntry fansToolsEntry = FansToolsEntry.PROFILE_CARD;
                                String strLIZJ = LIZJ(c19408410pj2);
                                if (c19408410pj2 != null && (cardEntry = c19408410pj2.LIZLLL) != null) {
                                    str = cardEntry.subtitle;
                                } else {
                                    str = null;
                                }
                                iRelationFansToolsService.LJI(fansToolsEntry, strLIZJ, str);
                                return true;
                            }

                            @Override // X.InterfaceC19408910po
                            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                                if (z && z2 && i == 0) {
                                    LJIIIIZZ(c19408410pj2);
                                }
                            }
                        };
                    }
                    return null;
                }
                return null;
            }
        };
    }

    public static IRelationFansToolsService LJIILJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRelationFansToolsService.class, false);
        if (serviceFromMap != null) {
            return (IRelationFansToolsService) serviceFromMap;
        }
        return LJIILL();
    }

    public static boolean LJIILLIIL() {
        Keva keva = C429301ey.LIZ;
        Object objLIZIZ = C429301ey.LIZIZ(Boolean.FALSE, "fans_tools_share_anim", true);
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objLIZIZ).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final void LJ() {
        if (!LJIILLIIL()) {
            Keva keva = C429301ey.LIZ;
            C429301ey.LIZJ(Boolean.TRUE, "fans_tools_share_anim", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final boolean LJFF() {
        if (!LJIIJ()) {
            return false;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (LJIILLIIL() || curUser.getIsFansToolBasicMode() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final boolean LJIIJ() {
        int value;
        HeatFlowInfo heatFlowInfo;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (heatFlowInfo = curUser.getHeatFlowInfo()) != null) {
            value = heatFlowInfo.getAwardAccessStatus();
        } else {
            value = AwardAccessStatus.NO_ACCESS_TO_FOOL_TOOLS.getValue();
        }
        AwardAccessStatus.Companion.getClass();
        if (AwardAccessStatus.Companion.LIZ(value) != AwardAccessStatus.NO_ACCESS_TO_FOOL_TOOLS) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final Drawable LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f08201a);
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final List<QUIModule> LJIIIIZZ(String str) {
        ArrayList arrayList = new ArrayList();
        if (!C419801dR.LIZ(55, str)) {
            arrayList.add(new FansToolsPostActionModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final void LJIIIZ(int i) {
        if (i == 1) {
            Keva keva = C429301ey.LIZ;
            C429301ey.LIZJ(Long.valueOf(System.currentTimeMillis()), "fans_tool_bar_show", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final boolean LIZLLL(int i) {
        if (!LJIIJ()) {
            return false;
        }
        if (i == 1) {
            if (!LJIILLIIL()) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = C429301ey.LIZ;
            Object objLIZIZ = C429301ey.LIZIZ(Long.valueOf(jCurrentTimeMillis), "fans_tool_bar_show", true);
            Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) objLIZIZ).longValue();
            if (jLongValue != jCurrentTimeMillis && jCurrentTimeMillis - jLongValue <= 604800000) {
                return false;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final Map<String, String> LIZ(Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("_pass_all")) == null || !Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null && entry.getKey() != null && !Intrinsics.areEqual(entry.getKey(), "_pass_all")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final boolean LJII(String enterFrom) {
        C01HP c01hp;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!StringUtilKt.isNotNullOrEmpty(enterFrom)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(enterFrom, "fanstong", false, 2, null)) {
            C01HP c01hp2 = C01HQ.LIZ;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c01hp = C01HQ.LIZ;
                C01HP c01hp3 = (C01HP) settingsManager.getValueSafely("relation_lynx_config", C01HP.class, c01hp);
                if (c01hp3 != null) {
                    c01hp = c01hp3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.set1.fan5", "g", "java/lang/Exception", ProfileManager.VERSION);
                c01hp = C01HQ.LIZ;
            }
            if (!c01hp.LIZ().contains(enterFrom)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final void requestFansToolUserFlowInfo(final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        String strSubstring = curUserId.substring(curUserId.length() - 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (Integer.parseInt(strSubstring) < C084100Dc.LIZ) {
            FansToolUserFlowInfoApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FansToolUserFlowInfoApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            C0G0B.LIZ(((FansToolUserFlowInfoApi) objCreate).fetch()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS893S0100000_9((Function1) callback, 196), 44), new AConsumerS115S0100000_28((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.following.fans.RelationFansToolsServiceImpl.requestFansToolUserFlowInfo.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    callback.invoke(Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            }, 44));
            return;
        }
        FansToolPublishedDialogContentSettings.LIZLLL = 0L;
        callback.invoke(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<java.lang.Boolean> LIZJ(com.ss.android.ugc.aweme.following.fans.FansToolsNoticeEntry r20) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.fans.RelationFansToolsServiceImpl.LIZJ(com.ss.android.ugc.aweme.following.fans.FansToolsNoticeEntry):io.reactivex.Observable");
    }

    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    public final FansToolsPublishedDialog LJIILIIL(AbsActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FansToolsPublishedDialog.Companion.getClass();
        return new FansToolsPublishedDialog(activity, aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd  */
    @Override // com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.following.fans.FansToolsEntry r8, java.lang.String r9, java.lang.String r10) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.fans.RelationFansToolsServiceImpl.LJI(com.ss.android.ugc.aweme.following.fans.FansToolsEntry, java.lang.String, java.lang.String):void");
    }
}
