package kotlin.jvm.internal;

import X.C0TFJ;
import X.C1232420i4D;
import X.C1365510lWs;
import X.C1365650lX6;
import X.C1366490lYS;
import X.C1375920lnf;
import X.C1375960lnj;
import X.C1380200luZ;
import X.InterfaceC1659530tB6;
import Y.ACListenerS66S0100000_29;
import android.app.Activity;
import android.graphics.Path;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.browse.MomentBrowseWithoutScopeView;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.browse.MomentBottomBarBrowsePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.infoSticker.CustomStickerUtils;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EraseMobUtils;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelDataComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes24.dex */
public class ALambdaS1014S0100000_29 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(C1365650lX6 c1365650lX6, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1365650lX6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(StickerPanelScene stickerPanelScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = stickerPanelScene;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(StickerPanelUIComponent stickerPanelUIComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = stickerPanelUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(MomentBrowseWithoutScopeView momentBrowseWithoutScopeView, int i) {
        super(3);
        this.$t = i;
        this.l0 = momentBrowseWithoutScopeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1014S0100000_29(BaseInfoStickerListView baseInfoStickerListView, BaseInfoStickerListView<DATA> baseInfoStickerListView2) {
        super(3);
        this.$t = baseInfoStickerListView2;
        this.l0 = baseInfoStickerListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(TextStickerInputLayoutV3.Template template, int i) {
        super(3);
        this.$t = i;
        this.l0 = template;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(EditEraseComponent editEraseComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = editEraseComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(CloseFriendsSettingsDialog closeFriendsSettingsDialog, int i) {
        super(3);
        this.$t = i;
        this.l0 = closeFriendsSettingsDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(MomentBottomBarBrowsePresenter momentBottomBarBrowsePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = momentBottomBarBrowsePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1014S0100000_29(C1366490lYS c1366490lYS, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1366490lYS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ((MomentBrowseWithoutScopeView) aLambdaS1014S0100000_29.l0).LIZLLL(jLongValue, (List) obj, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        String aid;
        MomentBrowseWithoutScopeView momentBrowseWithoutScopeView;
        List list = (List) obj;
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        MomentBottomBarBrowsePresenter momentBottomBarBrowsePresenter = (MomentBottomBarBrowsePresenter) aLambdaS1014S0100000_29.l0;
        Aweme aweme = momentBottomBarBrowsePresenter.l;
        String aid2 = null;
        if (aweme != null) {
            momentBottomBarBrowsePresenter.getClass();
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = momentBottomBarBrowsePresenter.l;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2) && (momentBrowseWithoutScopeView = momentBottomBarBrowsePresenter.o) != null) {
            momentBrowseWithoutScopeView.LIZLLL(jLongValue, list, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        CommonDataState state = (CommonDataState) obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        ((BaseInfoStickerListView) aLambdaS1014S0100000_29.l0).LJIIZILJ.onNext(new Tuple3(obj, Integer.valueOf(iIntValue), state));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        String str = (String) obj;
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        if (str != null) {
            EventBusWrapper.post(new C1365510lWs(str));
            VideoItemParams videoItemParams = ((C1365650lX6) aLambdaS1014S0100000_29.l0).h;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
                iFeedDataContextFeedDataContext.LJIILIIL(str, "none");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        if (!Intrinsics.areEqual(((C1366490lYS) aLambdaS1014S0100000_29.l0).j, "close_friends_moment") && str != null) {
            C1366490lYS c1366490lYS = (C1366490lYS) aLambdaS1014S0100000_29.l0;
            C1232420i4D c1232420i4D = new C1232420i4D(str, iIntValue2, iIntValue);
            c1232420i4D.LIZLLL = c1366490lYS.d.LJJ().getEnterFrom();
            EventBusWrapper.post(c1232420i4D);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        TextView button = (TextView) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        title.setText(R.string.__res_0x7f11b48d);
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS66S0100000_29((TextStickerInputLayoutV3.Template) aLambdaS1014S0100000_29.l0, 49));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        C1380200luZ item = (C1380200luZ) obj;
        int iIntValue = ((Number) obj2).intValue();
        Function0<Unit> cb = (Function0) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cb, "cb");
        ((StickerPanelScene) aLambdaS1014S0100000_29.l0).getUiActions().LJIIIZ.invoke(item, Integer.valueOf(iIntValue), cb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        C1375960lnj newSelectRegion = (C1375960lnj) obj2;
        Intrinsics.checkNotNullParameter((C1375960lnj) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newSelectRegion, "newSelectRegion");
        Intrinsics.checkNotNullParameter((Path) obj3, "<unused var>");
        if (((EditEraseComponent) aLambdaS1014S0100000_29.l0).getState().LIZ == 0) {
            ((EditEraseComponent) aLambdaS1014S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(302));
            EditEraseComponent editEraseComponent = (EditEraseComponent) aLambdaS1014S0100000_29.l0;
            C1375920lnf c1375920lnf = editEraseComponent.n;
            if (c1375920lnf != null) {
                editEraseComponent.F0(c1375920lnf, new ALambdaS303S0300000_29(editEraseComponent, c1375920lnf, newSelectRegion, 25));
            }
            EraseMobUtils.LIZIZ(((EditEraseComponent) aLambdaS1014S0100000_29.l0).getCreationData(), ((EditEraseComponent) aLambdaS1014S0100000_29.l0).o);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS1014S0100000_29 r6, java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) throws java.lang.NumberFormatException {
        /*
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r2 = r7.booleanValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            java.lang.Number r9 = (java.lang.Number) r9
            int r4 = r9.intValue()
            X.0wDM r3 = X.C1776250wDM.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CloseFriendsSettingsDialog >>> refresh list is success : "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " , friendCount : "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " , closeFriendCount : "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LIZJ(r3, r0)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog r0 = (com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog) r0
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.hasFriendListRefreshCompleted
            r1 = 1
            r0.set(r1)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog r0 = (com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog) r0
            r0.friendCount = r5
            X.0Qey r0 = r0.mLoadingDialog
            if (r0 == 0) goto L68
            boolean r0 = r0.isShowing()
            if (r0 != r1) goto L68
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog r0 = (com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog) r0
            X.0Qey r0 = r0.mLoadingDialog
            if (r0 == 0) goto L5c
            r0.dismiss()
        L5c:
            if (r2 == 0) goto L6a
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog r0 = (com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog) r0
            r0.handlerCloseFriendCheckClick()
        L65:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L68:
            if (r2 != 0) goto L65
        L6a:
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog r1 = (com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog) r1
            r0 = 2131844614(0x7f115e06, float:1.9322626E38)
            java.lang.String r0 = X.C534990Krm.LIZ(r0)
            r1.makeErrorToastAndDismiss(r0)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1014S0100000_29.invoke$9(kotlin.jvm.internal.ALambdaS1014S0100000_29, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r2) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS1014S0100000_29 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1014S0100000_29.invoke$5(kotlin.jvm.internal.ALambdaS1014S0100000_29, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1014S0100000_29 aLambdaS1014S0100000_29, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerId = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) aLambdaS1014S0100000_29.l0;
        stickerPanelUIComponent.s0().G00("我的", "custom", "other", iIntValue, false, stickerId, "我的", "custom_add", zBooleanValue);
        stickerPanelUIComponent.s0().VV0();
        Activity topActivity = ActivityStack.getTopActivity();
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setEffectId(stickerId);
        effect.setTags(CollectionsKt__CollectionsKt.arrayListOf("UploadImageSticker"));
        StickerPanelDataComponent stickerPanelDataComponentA0 = stickerPanelUIComponent.A0();
        stickerPanelDataComponentA0.getClass();
        String shootWay = stickerPanelDataComponentA0.u0().getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        String contentSource = stickerPanelDataComponentA0.u0().getContentSource();
        String contentType = stickerPanelDataComponentA0.u0().getContentType();
        String creationId = stickerPanelDataComponentA0.u0().getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        CustomStickerUtils.LIZ(topActivity, effect, true, new ShortVideoCommonParams(shootWay, contentSource, contentType, str, null, null, null, "sticker_panel_mine", null, null, null, null, null, Boolean.valueOf(C0TFJ.LIZ(stickerPanelDataComponentA0.u0()).isSocialCamera()), 8048), null);
        return Unit.INSTANCE;
    }
}
