package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1854680yFr;
import X.C1855030yGQ;
import X.C1855110yGY;
import X.C1855160yGd;
import X.C1855400yH1;
import X.InterfaceC1723170upk;
import X.InterfaceC1743910vNC;
import X.InterfaceC1747650vTE;
import X.InterfaceC1754700veb;
import X.InterfaceC1844010xye;
import X.InterfaceC1844340xzB;
import X.InterfaceC1844700xzl;
import X.InterfaceC1854760yFz;
import X.InterfaceC1854770yG0;
import X.InterfaceC1854960yGJ;
import X.InterfaceC1855770yHc;
import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.IMHunterContainerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService;
import com.ss.android.ugc.aweme.im.incentive_chat.api.dynamic.DynamicIndicatorAB;
import com.ss.android.ugc.aweme.im.incentive_chat.api.fake.IIncentiveFakeNoticeHelper;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.IIncentiveChatPrizeDrawManager;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIncentiveChatCommonExp;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.fake.IncentiveFakeNoticeHelper;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.repo.IncentiveChatCircleGroupManager;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar.IncentiveTopbarLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar.IncentiveTopbarUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.ui.IncentiveShareIntroductionDialog;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.utils.IncentiveChatStorageUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.IndicatorInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class IMIncentiveChatServiceImpl implements IIMIncentiveChatService {
    public static volatile IMIncentiveChatServiceImpl LIZ;

    public static IMIncentiveChatServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (IMIncentiveChatServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMIncentiveChatServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final IIncentiveFakeNoticeHelper LIZ() {
        return IncentiveFakeNoticeHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1723170upk LIZIZ() {
        return C1855030yGQ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1844700xzl LJ() {
        return IMIncentiveChatTaskServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1844340xzB LJFF() {
        return IMIncentiveChatInvitePanelServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1747650vTE router() {
        return C1854680yFr.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1844010xye share() {
        return new InterfaceC1844010xye() { // from class: X.0xzu
            @Override // X.InterfaceC1844010xye
            public final List<ChatRelation> LIZLLL() {
                return C0KA1.LIZ();
            }

            @Override // X.InterfaceC1844010xye
            public final boolean LIZIZ() {
                return C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
            }

            @Override // X.InterfaceC1844010xye
            public final List<IMContact> LIZJ() {
                List listLIZ = C0KA1.LIZ();
                if (listLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("findIncentiveChatInsertItem relations.size=");
                    sb.append(((ArrayList) listLIZ).size());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    Object objBlockingFirst = C0KA1.LIZIZ(ABIncentiveChatCommonExp.LIZ().length, listLIZ).blockingFirst();
                    Intrinsics.checkNotNullExpressionValue(objBlockingFirst, "blockingFirst(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : (Iterable) objBlockingFirst) {
                        if (C1855640yHP.LIZLLL((ChatRelation) ((Pair) obj).getSecond())) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("findIncentiveChatInsertItem ret=");
                        sb2.append(pair);
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                        arrayList2.add(pair.getFirst());
                    }
                    return arrayList2;
                }
                IMLog iMLog = IMLog.LIZ;
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1844010xye
            public final Observable LIZ(int i, List incentiveRelations) {
                Intrinsics.checkNotNullParameter(incentiveRelations, "incentiveRelations");
                return C0KA1.LIZIZ(i, incentiveRelations);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1854760yFz ui() {
        return new InterfaceC1854760yFz() { // from class: X.0yFy
            @Override // X.InterfaceC1854760yFz
            public final C1854990yGM LIZIZ() {
                return C1854990yGM.LIZ;
            }

            @Override // X.InterfaceC1854760yFz
            public final void LIZJ(C1721390ums ripsBindHelper) {
                Intrinsics.checkNotNullParameter(ripsBindHelper, "ripsBindHelper");
                ripsBindHelper.LIZ(new IncentiveTopbarUI(ripsBindHelper.LIZIZ), R.id.h0d, IncentiveTopbarUI.class, IncentiveTopbarLogic.class, C1857800yKt.class);
            }

            public final InterfaceC1854850yG8 LJII(IMContact iMContact) {
                String uidS;
                String strLIZJ;
                boolean zIsGroupChat;
                if (iMContact instanceof IMConversation) {
                    IMConversation iMConversation = (IMConversation) iMContact;
                    zIsGroupChat = iMConversation.isGroupChat();
                    strLIZJ = iMConversation.getConversationId();
                } else {
                    if (iMContact != null) {
                        uidS = iMContact.getUidS();
                    } else {
                        uidS = null;
                    }
                    strLIZJ = C1754620veT.LIZJ(uidS);
                    zIsGroupChat = false;
                }
                return LIZLLL(strLIZJ, zIsGroupChat);
            }

            @Override // X.InterfaceC1854760yFz
            public final AppImageUri LJ(IMContact iMContact) {
                Pair<String, Integer> pairLIZIZ;
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                if (!c1855070yGU.LIZJ().LJIIL(C1846190y2A.LIZ) || ((!c1855070yGU.LIZJ().LJII(iMContact) && !c1855070yGU.LIZJ().LJIIJ(iMContact)) || (pairLIZIZ = LJII(iMContact).LIZIZ()) == null)) {
                    return null;
                }
                String first = pairLIZIZ.getFirst();
                int iIntValue = pairLIZIZ.getSecond().intValue();
                AppImageUri appImageUri = AppImageUri.parse(first);
                if (appImageUri != null) {
                    return appImageUri;
                }
                return AppImageUri.parse(iIntValue);
            }

            @Override // X.InterfaceC1854760yFz
            public final SpannableStringBuilder LJFF(IMContact iMContact) {
                InterfaceC1854850yG8 interfaceC1854850yG8LJII;
                Pair<String, Integer> pairLIZJ;
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                if (c1855070yGU.LIZJ().LJIIL(C1846190y2A.LIZ) && ((c1855070yGU.LIZJ().LJII(iMContact) || c1855070yGU.LIZJ().LJIIJ(iMContact)) && iMContact != null && (interfaceC1854850yG8LJII = LJII(iMContact)) != null && (pairLIZJ = interfaceC1854850yG8LJII.LIZJ()) != null)) {
                    String first = pairLIZJ.getFirst();
                    int iIntValue = pairLIZJ.getSecond().intValue();
                    Drawable drawableLIZJ = UIManager.LIZ.LIZJ(first);
                    if (drawableLIZJ != null || (drawableLIZJ = ContextCompat.getDrawable(C1740710vI2.LIZJ(), iIntValue)) != null) {
                        CenterImageSpan centerImageSpan = new CenterImageSpan(drawableLIZJ);
                        float f = 14;
                        centerImageSpan.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        centerImageSpan.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        centerImageSpan.d = 0;
                        WeakReference<Drawable> weakReference = centerImageSpan.e;
                        if (weakReference != null) {
                            weakReference.clear();
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(centerImageSpan, 0, 1, 17);
                        return spannableStringBuilder;
                    }
                }
                return null;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0yHT] */
            @Override // X.InterfaceC1854760yFz
            public final C1855680yHT LJI(ViewStub viewStub, SessionInfo sessionInfo) {
                if (!(sessionInfo instanceof SessionInfo)) {
                    sessionInfo = null;
                }
                return new InterfaceC1855730yHY(viewStub, sessionInfo) { // from class: X.0yHT
                    public final ViewStub LIZIZ;
                    public final SessionInfo LIZJ;
                    public IMHunterContainerView LIZLLL;
                    public boolean LJ;
                    public boolean LJFF;

                    @Override // X.InterfaceC1855730yHY
                    public final void onDestroy() {
                        IMHunterContainerView iMHunterContainerView = this.LIZLLL;
                        if (iMHunterContainerView != null) {
                            iMHunterContainerView.destroy();
                        }
                    }

                    public final JSONObject LIZIZ(boolean z) throws JSONException {
                        JSONObject jSONObject;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("enter_method", "chat_top_bar");
                            if (z) {
                                jSONObject3.put("enter_from", "chat_half");
                            } else {
                                jSONObject3.put("enter_from", "chat");
                            }
                            jSONObject2.put("log_info", jSONObject3);
                            IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
                            IncentiveChatModelImpl incentiveChatModelImpl2 = C1855400yH1.LIZ;
                            SessionInfo sessionInfo2 = this.LIZJ;
                            boolean z2 = false;
                            if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                                z2 = true;
                            }
                            C1855180yGf c1855180yGfLJIL = incentiveChatModelImpl2.LJIL(z2, true);
                            if (c1855180yGfLJIL != null) {
                                jSONObject = FormatExtensionKtKt.toJSONObject(c1855180yGfLJIL);
                            } else {
                                jSONObject = null;
                            }
                            jSONObject2.put("activity_info", jSONObject);
                            return jSONObject2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.dy.DynamicIndicatorView", "gclid", "java/lang/Exception", ProfileManager.VERSION);
                            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getClientData error: ");
                            sb.append(e.getMessage());
                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                            return jSONObject2;
                        }
                    }

                    @Override // X.InterfaceC1855730yHY
                    public final void LIZ(C1855710yHW indicatorState) {
                        boolean z;
                        String strLIZJ;
                        String strLIZIZ;
                        String conversationId;
                        ViewStub viewStub2;
                        Intrinsics.checkNotNullParameter(indicatorState, "indicatorState");
                        IMModuleTag iMModuleTag = IMModuleTag.DYNAMIC_INDICATOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bind indicator:  isMarkHide: ");
                        sb.append(indicatorState.LIZIZ);
                        sb.append(", isRealShow: ");
                        sb.append(indicatorState.LIZ);
                        sb.append(' ');
                        String conversationId2 = null;
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        boolean z2 = indicatorState.LIZIZ;
                        boolean z3 = indicatorState.LIZ;
                        if (z2) {
                            IMHunterContainerView iMHunterContainerView = this.LIZLLL;
                            if (iMHunterContainerView != null) {
                                iMHunterContainerView.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        if (z3) {
                            IMHunterContainerView iMHunterContainerView2 = this.LIZLLL;
                            if (iMHunterContainerView2 != null) {
                                iMHunterContainerView2.setVisibility(0);
                            }
                            if (!this.LJ && (viewStub2 = this.LIZIZ) != null) {
                                this.LJ = true;
                                View viewInflate = viewStub2.inflate();
                                if (!(viewInflate instanceof ViewGroup)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(viewInflate.getClass().getName());
                                    sb2.append(" ViewStub must be a ViewGroup!");
                                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                                }
                                viewInflate.setClipToOutline(false);
                                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.aweme.im.platform.host.business.crossplatform.IMHunterContainerView");
                                this.LIZLLL = (IMHunterContainerView) viewInflate;
                            }
                            if (this.LJFF) {
                                C557901zi c557901zi = InterfaceC1855730yHY.LIZ;
                                Map<String, String> map = indicatorState.LIZLLL;
                                c557901zi.getClass();
                                String strLIZ = C557901zi.LIZ(map);
                                boolean z4 = indicatorState.LIZJ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("doUpdate indicator: serverData: ");
                                sb3.append(strLIZ);
                                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb3), null);
                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                SessionInfo sessionInfo2 = this.LIZJ;
                                if (sessionInfo2 != null) {
                                    conversationId = sessionInfo2.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                                IMHunterContainerView iMHunterContainerView3 = this.LIZLLL;
                                if (iMHunterContainerView3 != null) {
                                    SessionInfo sessionInfo3 = this.LIZJ;
                                    if (sessionInfo3 != null) {
                                        conversationId2 = sessionInfo3.getConversationId();
                                    }
                                    IMHunterContainerView.LJJ(iMHunterContainerView3, conversationLJII, conversationId2, strLIZ, LIZIZ(z4), 4);
                                    return;
                                }
                                return;
                            }
                            C557901zi c557901zi2 = InterfaceC1855730yHY.LIZ;
                            Map<String, String> map2 = indicatorState.LIZLLL;
                            c557901zi2.getClass();
                            String strLIZ2 = C557901zi.LIZ(map2);
                            boolean z5 = indicatorState.LIZJ;
                            PlatformAbility.LIZIZ.getHunter().LIZLLL("im_commerce_card");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("doBind indicator: serverData: ");
                            sb4.append(strLIZ2);
                            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb4), null);
                            SessionInfo sessionInfo4 = this.LIZJ;
                            if (sessionInfo4 != null && sessionInfo4.isGroupChat()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str = "";
                            if (z) {
                                C962830b3O c962830b3OLIZ = ((C962820b3N) DynamicIndicatorAB.LIZIZ.getValue()).LIZ();
                                if (c962830b3OLIZ != null && (strLIZIZ = c962830b3OLIZ.LIZIZ()) != null) {
                                    str = strLIZIZ;
                                }
                                LIZJ(str, strLIZ2, z5);
                                return;
                            }
                            SessionInfo sessionInfo5 = this.LIZJ;
                            if (sessionInfo5 == null || !sessionInfo5.isSingleChat()) {
                                return;
                            }
                            C962830b3O c962830b3OLIZ2 = ((C962820b3N) DynamicIndicatorAB.LIZIZ.getValue()).LIZ();
                            if (c962830b3OLIZ2 != null && (strLIZJ = c962830b3OLIZ2.LIZJ()) != null) {
                                str = strLIZJ;
                            }
                            LIZJ(str, strLIZ2, z5);
                            return;
                        }
                        IMHunterContainerView iMHunterContainerView4 = this.LIZLLL;
                        if (iMHunterContainerView4 == null) {
                            return;
                        }
                        iMHunterContainerView4.setVisibility(8);
                    }

                    {
                        this.LIZIZ = viewStub;
                        this.LIZJ = sessionInfo;
                    }

                    public final void LIZJ(String str, String str2, boolean z) {
                        String conversationId;
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        SessionInfo sessionInfo2 = this.LIZJ;
                        String conversationId2 = null;
                        if (sessionInfo2 != null) {
                            conversationId = sessionInfo2.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                        IMHunterContainerView iMHunterContainerView = this.LIZLLL;
                        if (iMHunterContainerView != null) {
                            Uri uri = Uri.parse(str);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            SessionInfo sessionInfo3 = this.LIZJ;
                            if (sessionInfo3 != null) {
                                conversationId2 = sessionInfo3.getConversationId();
                            }
                            IMHunterContainerView.LJIL(iMHunterContainerView, uri, conversationLJII, conversationId2, str2, LIZIZ(z), 8);
                        }
                        this.LJFF = true;
                    }
                };
            }

            @Override // X.InterfaceC1854760yFz
            public final InterfaceC1854850yG8 LIZLLL(String str, boolean z) {
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1854800yG3[]{new InterfaceC1854800yG3() { // from class: X.0yG1
                    @Override // X.InterfaceC1854800yG3
                    public final boolean LIZIZ(String str2) {
                        return true;
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final boolean LJIILJJIL(String str2, boolean z2) {
                        return true;
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final int priority() {
                        return 0;
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final InterfaceC1854850yG8 LIZ(boolean z2) {
                        if (z2) {
                            return C1854830yG6.LIZ;
                        }
                        return C1854840yG7.LIZ;
                    }
                }, C1854990yGM.LIZ, new InterfaceC1854800yG3() { // from class: X.0yGK
                    @Override // X.InterfaceC1854800yG3
                    public final int priority() {
                        return 3;
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final InterfaceC1854850yG8 LIZ(boolean z2) {
                        if (z2) {
                            return new AbstractC1854920yGF() { // from class: X.0yGB
                                public final /* synthetic */ C1854830yG6 LIZ = C1854830yG6.LIZ;

                                @Override // X.InterfaceC1854850yG8
                                public final String LIZ() {
                                    return "suppressed";
                                }

                                @Override // X.InterfaceC1854850yG8
                                public final Pair<String, Integer> LIZIZ() {
                                    return this.LIZ.LIZIZ();
                                }

                                @Override // X.InterfaceC1854850yG8
                                public final Pair<String, Integer> LIZJ() {
                                    return this.LIZ.LIZJ();
                                }

                                @Override // X.InterfaceC1854850yG8
                                public final String getText() {
                                    this.LIZ.getClass();
                                    return null;
                                }
                            };
                        }
                        return new AbstractC1854920yGF() { // from class: X.0yGC
                            public final /* synthetic */ C1854840yG7 LIZ = C1854840yG7.LIZ;

                            @Override // X.InterfaceC1854850yG8
                            public final String LIZ() {
                                return "suppressed";
                            }

                            @Override // X.InterfaceC1854850yG8
                            public final Pair<String, Integer> LIZIZ() {
                                return this.LIZ.LIZIZ();
                            }

                            @Override // X.InterfaceC1854850yG8
                            public final Pair<String, Integer> LIZJ() {
                                return this.LIZ.LIZJ();
                            }

                            @Override // X.InterfaceC1854850yG8
                            public final String getText() {
                                this.LIZ.getClass();
                                return null;
                            }
                        };
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final boolean LIZIZ(String str2) {
                        C504950JkQ c504950JkQLJIIJJI;
                        if (str2 == null) {
                            return false;
                        }
                        boolean z2 = true;
                        C1855820yHh value = C1855400yH1.LIZ.LJFF(str2, ConversationExtKt.LLIFFJFJJ(str2), true).getValue();
                        if (value == null || (c504950JkQLJIIJJI = value.LJIIJJI()) == null) {
                            return false;
                        }
                        if (c504950JkQLJIIJJI.LIZIZ() != 1) {
                            z2 = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        if (boolValueOf == null) {
                            return false;
                        }
                        return boolValueOf.booleanValue();
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final boolean LJIILJJIL(String str2, boolean z2) {
                        IndicatorInfo indicatorInfoLJ;
                        C1855180yGf c1855180yGfLJIL = C1855400yH1.LIZ.LJIL(z2, false);
                        if (c1855180yGfLJIL == null || (indicatorInfoLJ = c1855180yGfLJIL.LJ()) == null || indicatorInfoLJ.getSuppressionStyle() != 1) {
                            return false;
                        }
                        return true;
                    }
                }, new InterfaceC1854800yG3() { // from class: X.0yGL
                    @Override // X.InterfaceC1854800yG3
                    public final int priority() {
                        return 2;
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final InterfaceC1854850yG8 LIZ(boolean z2) {
                        if (z2) {
                            return new AbstractC1854910yGE() { // from class: X.0yG9
                                public final /* synthetic */ C1854830yG6 LIZ = C1854830yG6.LIZ;

                                @Override // X.InterfaceC1854850yG8
                                public final String LIZ() {
                                    return "cool";
                                }

                                @Override // X.InterfaceC1854850yG8
                                public final Pair<String, Integer> LIZIZ() {
                                    return this.LIZ.LIZIZ();
                                }

                                @Override // X.InterfaceC1854850yG8
                                public final Pair<String, Integer> LIZJ() {
                                    return this.LIZ.LIZJ();
                                }

                                @Override // X.InterfaceC1854850yG8
                                public final String getText() {
                                    this.LIZ.getClass();
                                    return null;
                                }
                            };
                        }
                        return new AbstractC1854910yGE() { // from class: X.0yGA
                            public final /* synthetic */ C1854840yG7 LIZ = C1854840yG7.LIZ;

                            @Override // X.InterfaceC1854850yG8
                            public final String LIZ() {
                                return "cool";
                            }

                            @Override // X.InterfaceC1854850yG8
                            public final Pair<String, Integer> LIZIZ() {
                                return this.LIZ.LIZIZ();
                            }

                            @Override // X.InterfaceC1854850yG8
                            public final Pair<String, Integer> LIZJ() {
                                return this.LIZ.LIZJ();
                            }

                            @Override // X.InterfaceC1854850yG8
                            public final String getText() {
                                this.LIZ.getClass();
                                return null;
                            }
                        };
                    }

                    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
                    @Override // X.InterfaceC1854800yG3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZIZ(java.lang.String r10) {
                        /*
                            r9 = this;
                            r8 = 0
                            if (r10 == 0) goto L4e
                            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl r1 = X.C1855400yH1.LIZ
                            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLIFFJFJJ(r10)
                            r6 = 1
                            androidx.lifecycle.MutableLiveData r0 = r1.LJFF(r10, r0, r6)
                            java.lang.Object r0 = r0.getValue()
                            X.0yHh r0 = (X.C1855820yHh) r0
                            if (r0 == 0) goto L4e
                            X.0JkP r7 = r0.LJ()
                            if (r7 == 0) goto L4e
                            boolean r0 = r7.LIZIZ()
                            if (r0 == 0) goto L4f
                            long r3 = r7.LIZLLL()
                            com.im.platform.PlatformAbility r5 = com.im.platform.PlatformAbility.LIZIZ
                            X.0yXy r0 = r5.getSpecAct()
                            long r1 = r0.getServerTime()
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 > 0) goto L4f
                            long r3 = r7.LIZJ()
                            X.0yXy r0 = r5.getSpecAct()
                            long r1 = r0.getServerTime()
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L4f
                        L44:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
                            if (r0 == 0) goto L4e
                            boolean r8 = r0.booleanValue()
                        L4e:
                            return r8
                        L4f:
                            r6 = 0
                            goto L44
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1854980yGL.LIZIZ(java.lang.String):boolean");
                    }

                    @Override // X.InterfaceC1854800yG3
                    public final boolean LJIILJJIL(String str2, boolean z2) {
                        IndicatorInfo indicatorInfoLJ;
                        C1855180yGf c1855180yGfLJIL = C1855400yH1.LIZ.LJIL(z2, false);
                        if (c1855180yGfLJIL == null) {
                            return false;
                        }
                        IndicatorInfo indicatorInfoLJ2 = c1855180yGfLJIL.LJ();
                        if ((indicatorInfoLJ2 == null || indicatorInfoLJ2.getCoolDownStyle() != 2) && ((indicatorInfoLJ = c1855180yGfLJIL.LJ()) == null || indicatorInfoLJ.getCoolDownStyle() != 1)) {
                            return false;
                        }
                        return true;
                    }
                }});
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListOf) {
                    if (((InterfaceC1854800yG3) obj).LJIILJJIL(str, z)) {
                        arrayList.add(obj);
                    }
                }
                for (InterfaceC1854800yG3 interfaceC1854800yG3 : CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(43))) {
                    if (interfaceC1854800yG3.LIZIZ(str)) {
                        InterfaceC1854850yG8 interfaceC1854850yG8LIZ = interfaceC1854800yG3.LIZ(z);
                        IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Indicator state：");
                        sb.append(interfaceC1854850yG8LIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), MapsKt__MapsJVMKt.mapOf(new Pair("conversationId", str)));
                        return interfaceC1854850yG8LIZ;
                    }
                }
                if (z) {
                    return C1854830yG6.LIZ;
                }
                return C1854840yG7.LIZ;
            }

            @Override // X.InterfaceC1854760yFz
            public final void LIZ(Context context, final int i, final int i2, final C1847450y4C c1847450y4C) {
                IncentiveShareIntroductionDialog.Companion.getClass();
                if (i >= 0 && i <= 2 && i2 >= ShareScene.PRIVATE.getValue() && i2 <= ShareScene.GROUP.getValue()) {
                    if (context == null) {
                        context = PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
                    }
                    if (context != null) {
                        final IncentiveShareIntroductionDialog incentiveShareIntroductionDialog = new IncentiveShareIntroductionDialog(context, i, i2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryShowIncentiveShareIntroductionDialog, shouldShow=");
                        sb.append(C1845720y1P.LIZ());
                        IMLog.i("IncentiveShareIntroduction", StringBuilderCache.release(sb));
                        incentiveShareIntroductionDialog.setOnShowListener(new DialogInterface.OnShowListener(c1847450y4C, i) { // from class: X.0y1Q
                            public final /* synthetic */ InterfaceC1845750y1S a;

                            @Override // android.content.DialogInterface.OnShowListener
                            public final void onShow(DialogInterface dialogInterface) {
                                int iIntValue;
                                IMLog.i("IncentiveShareIntroduction", "IncentiveShareIntroductionDialog onShow");
                                Integer num = IncentiveChatStorageUtils.LIZ;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                int i3 = iIntValue + 1;
                                ((Keva) IncentiveChatStorageUtils.LIZIZ.getValue()).storeInt("share_introduction", i3);
                                IncentiveChatStorageUtils.LIZ = Integer.valueOf(i3);
                                InterfaceC1845750y1S interfaceC1845750y1S = this.a;
                                if (interfaceC1845750y1S != null) {
                                    interfaceC1845750y1S.onShow();
                                }
                            }
                        });
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(incentiveShareIntroductionDialog, new DialogInterface.OnDismissListener() { // from class: X.0y1R
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("IncentiveShareIntroductionDialog onDismiss isConfirmed=");
                                sb2.append(incentiveShareIntroductionDialog.isConfirmed);
                                IMLog.i("IncentiveShareIntroduction", StringBuilderCache.release(sb2));
                                if (incentiveShareIntroductionDialog.isConfirmed) {
                                    InterfaceC1845750y1S interfaceC1845750y1S = c1847450y4C;
                                    if (interfaceC1845750y1S != null) {
                                        interfaceC1845750y1S.LIZ(i, i2, true);
                                        return;
                                    }
                                    return;
                                }
                                InterfaceC1845750y1S interfaceC1845750y1S2 = c1847450y4C;
                                if (interfaceC1845750y1S2 == null) {
                                    return;
                                }
                                interfaceC1845750y1S2.onDismiss();
                            }
                        });
                        if (Intrinsics.areEqual(C1845720y1P.LIZ(), Boolean.TRUE)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(incentiveShareIntroductionDialog);
                            return;
                        } else {
                            c1847450y4C.LIZ(i, i2, false);
                            return;
                        }
                    }
                    c1847450y4C.LIZ(i, i2, false);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1854770yG0 LIZJ() {
        IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
        return C1855400yH1.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1854960yGJ LJI() {
        IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
        return C1855400yH1.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1743910vNC LJIIIIZZ() {
        IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
        return C1855400yH1.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1855770yHc storage() {
        return C1855160yGd.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final IIncentiveChatPrizeDrawManager LIZLLL() {
        return C1855110yGY.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1754700veb LJII() {
        return IncentiveChatCircleGroupManager.LJII.LIZIZ();
    }
}
