package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C0KVA;
import X.C1702080uHj;
import X.C1745320vPT;
import X.C1750190vXK;
import X.C555440Ljf;
import X.C693502gU;
import X.InterfaceC576170Mc0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMToastUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.FacialGuessCell;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialGuessCell extends AbstractC576280McB {
    public Integer i;
    public Integer j;
    public RemoteImageView k;
    public RemoteImageView l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f10498m;
    public DuxTextView n;
    public RecognizeSenseExerciseGetResponse o;
    public RecognizeSenseAnswerGetResponse p;
    public final Lazy q;

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        FrameLayout frameLayout;
        super.LJFF();
        View view = this.d;
        DuxTextView duxTextView = null;
        if (view != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.myt);
        } else {
            remoteImageView = null;
        }
        this.k = remoteImageView;
        View view2 = this.d;
        if (view2 != null) {
            remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.myw);
        } else {
            remoteImageView2 = null;
        }
        this.l = remoteImageView2;
        View view3 = this.d;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.myy);
        } else {
            frameLayout = null;
        }
        this.f10498m = frameLayout;
        View view4 = this.d;
        if (view4 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.myz);
        }
        this.n = duxTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        Long lValueOf;
        RefMsgHint refMsgHint = this.g;
        final SessionInfo sessionInfo = null;
        if (refMsgHint != null) {
            lValueOf = Long.valueOf(refMsgHint.getRefMsgId());
        } else {
            lValueOf = null;
        }
        if (lValueOf == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "messageId is null");
            Lazy lazy = IMToastUtils.LIZ;
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            String string = this.f.getString(R.string.__res_0x7f113f0c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            IMToastUtils.LIZ(topActivity, string, 1);
            return;
        }
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null) {
            sessionInfo = interfaceC576170Mc0.getSessionInfo();
        }
        C1745320vPT.LIZ().LJ(CollectionsKt__CollectionsKt.mutableListOf(lValueOf), "FacialGuessCell.singleClick", new IRequestListener<List<? extends Message>>() { // from class: X.1Cu2
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMLog2.LIZJ(IMModuleTag.CHAT_MANGGUO_CARD, "can't find target message");
                Lazy lazy2 = IMToastUtils.LIZ;
                Activity topActivity2 = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                String string2 = this.a.f.getString(R.string.__res_0x7f113f0c);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                IMToastUtils.LIZ(topActivity2, string2, 1);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Message> list) {
                Message message;
                String conversationId;
                BaseContent refMsgContent;
                FacialGuessContent facialGuessContent;
                boolean zLJFF;
                FragmentActivity fragmentActivity;
                SessionInfo sessionInfo2;
                List<? extends Message> list2 = list;
                if (list2 != null) {
                    message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                } else {
                    message = null;
                }
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                InterfaceC576170Mc0 interfaceC576170Mc02 = this.a.e;
                if (interfaceC576170Mc02 != null && (sessionInfo2 = interfaceC576170Mc02.getSessionInfo()) != null) {
                    conversationId = sessionInfo2.getConversationId();
                } else {
                    conversationId = null;
                }
                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                RefMsgHint refMsgHint2 = this.a.g;
                if (refMsgHint2 != null) {
                    refMsgContent = refMsgHint2.getRefMsgContent();
                } else {
                    refMsgContent = null;
                }
                if (refMsgContent instanceof FacialGuessContent) {
                    facialGuessContent = (FacialGuessContent) refMsgContent;
                } else {
                    facialGuessContent = null;
                }
                if (sessionInfo != null && message != null && conversationLJII != null && facialGuessContent != null) {
                    boolean zAreEqual = Intrinsics.areEqual(facialGuessContent.getSecExerciseUid(), PlatformAbility.LIZIZ.getAccount().getCurSecUserId());
                    FacialGuessCell facialGuessCell = this.a;
                    int type = facialGuessContent.getType();
                    facialGuessCell.getClass();
                    switch (type) {
                        case 16600:
                            zLJFF = IMFacialManager.LJ(facialGuessCell.i, facialGuessCell.j);
                            break;
                        case 16601:
                            zLJFF = IMFacialManager.LJ(facialGuessCell.i, facialGuessCell.j);
                            break;
                        case 16602:
                            zLJFF = IMFacialManager.LJFF(facialGuessCell.i, facialGuessCell.j);
                            break;
                        default:
                            Lazy lazy2 = IMToastUtils.LIZ;
                            Activity topActivity2 = ActivityStack.getTopActivity();
                            Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                            String string2 = this.a.f.getString(R.string.__res_0x7f113f0c);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            IMToastUtils.LIZ(topActivity2, string2, 1);
                            return;
                    }
                    if (zLJFF) {
                        switch (facialGuessContent.getType()) {
                            case 16600:
                                IMFacialManager.LJIIIZ(sessionInfo, message, conversationLJII, facialGuessContent);
                                break;
                            case 16601:
                                FacialGuessCell facialGuessCell2 = this.a;
                                Context context = facialGuessCell2.f;
                                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                    IMFacialManager.LJII(context, fragmentActivity, zAreEqual, facialGuessCell2.o, facialGuessContent, sessionInfo, message, conversationLJII);
                                    break;
                                }
                                break;
                            case 16602:
                                IMFacialManager.LJIIIIZZ(this.a.p, facialGuessContent, sessionInfo, message, conversationLJII);
                                break;
                        }
                        return;
                    }
                    Lazy lazy22 = IMToastUtils.LIZ;
                    Activity topActivity22 = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity22, "getTopActivity(...)");
                    String string22 = this.a.f.getString(R.string.__res_0x7f113f0c);
                    Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                    IMToastUtils.LIZ(topActivity22, string22, 1);
                    return;
                }
                Lazy lazy3 = IMToastUtils.LIZ;
                Activity topActivity3 = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity3, "getTopActivity(...)");
                String string3 = this.a.f.getString(R.string.__res_0x7f113f0c);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                IMToastUtils.LIZ(topActivity3, string3, 1);
            }
        });
    }

    public final void LJIJJLI(String str) {
        C555440Ljf c555440Ljf = new C555440Ljf(this.l);
        c555440Ljf.LIZ.LIZLLL = str;
        c555440Ljf.LIZ("cause_FacialGuessCell_bind_iconDefault");
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    public final void LJIJJ(RecognizeSenseAnswerGetResponse recognizeSenseAnswerGetResponse) {
        String defaultCardIcon;
        FacialGuessCardData result;
        C0KVA c0kvaLJJLIIJ = recognizeSenseAnswerGetResponse.LJJLIIJ();
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData != null && (result = facialGuessCardData.getResult()) != null) {
            defaultCardIcon = result.getDefaultCardIcon();
        } else {
            defaultCardIcon = null;
        }
        Integer num = this.i;
        if (num != null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setFacialGuessStatus(num.intValue());
        }
        if (!IMFacialManager.LIZJ()) {
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "ref card processResultIcon, allActive false", null);
            LJIJJLI(defaultCardIcon);
            return;
        }
        if (!IMFacialManager.LIZIZ(num)) {
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "ref card processResultIcon, activeStatus false", null);
            LJIJJLI(defaultCardIcon);
            return;
        }
        Integer numLJJLIIIJLLLLLLLZ = recognizeSenseAnswerGetResponse.LJJLIIIJLLLLLLLZ();
        int value = ExerciseStatusEnum.ExerciseStatusDelete.getValue();
        if (numLJJLIIIJLLLLLLLZ == null || numLJJLIIIJLLLLLLLZ.intValue() != value) {
            int value2 = ExerciseStatusEnum.ExerciseStatusExpired.getValue();
            if (numLJJLIIIJLLLLLLLZ == null || numLJJLIIIJLLLLLLLZ.intValue() != value2) {
                IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "ref card processResultIcon, exerciseStatus default", null);
                if (c0kvaLJJLIIJ != null) {
                    C555440Ljf c555440Ljf = new C555440Ljf(this.l);
                    c555440Ljf.LIZ("cause_AbsSpringCommonCellHolder_bind");
                    c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf.LIZ.setUsePrivate(true);
                    c555440Ljf.LIZ.setUseEncrypt(false);
                    ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
                    String strLIZJ = c0kvaLJJLIIJ.LIZJ();
                    String strLIZ = c0kvaLJJLIIJ.LIZ();
                    String strLIZLLL = c0kvaLJJLIIJ.LIZLLL();
                    imFrescoHelper.getClass();
                    c555440Ljf.LIZ.setUrlModel(ImFrescoHelper.LJIILL(strLIZJ, strLIZ, strLIZLLL));
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    return;
                }
                if (defaultCardIcon != null) {
                    C555440Ljf c555440Ljf2 = new C555440Ljf(this.l);
                    c555440Ljf2.LIZ.LIZLLL = defaultCardIcon;
                    c555440Ljf2.LIZ("cause_AbsSpringCommonCellHolder_bind");
                    c555440Ljf2.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    return;
                }
                RemoteImageView remoteImageView = this.l;
                if (remoteImageView == null) {
                    return;
                }
                remoteImageView.setImageDrawable(null);
                return;
            }
        }
        IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "ref card processResultIcon, exerciseStatus delete or expired", null);
        LJIJJLI(defaultCardIcon);
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        C693502gU.LIZ("FacialGuessCell-bind", new ALambdaS573S0200000_48(this, refMsgHint, 26));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialGuessCell(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c5d);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        IMKevaConfig.Companion.getClass();
        this.i = Integer.valueOf(C1750190vXK.LIZ().getFacialGuessStatus());
        this.j = Integer.valueOf(ExerciseStatusEnum.ExerciseStatusDefault.getValue());
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 295));
    }

    public final void LJIL(FacialGuessContent facialGuessContent, boolean z) {
        String refUrl;
        Drawable drawable;
        if (z) {
            refUrl = facialGuessContent.getRefDarkUrl();
        } else {
            refUrl = facialGuessContent.getRefUrl();
        }
        if (refUrl != null && refUrl.length() > 0) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.k);
            c555440Ljf.LIZ("cause_FacialGuessCell_bind_imageView");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = refUrl;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        if (z) {
            drawable = ContextCompat.getDrawable(this.f, R.drawable.im_ic_facial_guess_ref_bg_dark_3_old);
        } else {
            drawable = ContextCompat.getDrawable(this.f, R.drawable.im_ic_facial_guess_ref_bg_light_3_old);
        }
        RemoteImageView remoteImageView = this.k;
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setImageDrawable(drawable);
    }
}
