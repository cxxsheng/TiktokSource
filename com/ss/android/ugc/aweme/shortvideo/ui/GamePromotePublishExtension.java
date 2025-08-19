package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0K3E;
import X.C1030040cnn;
import X.C16YH;
import X.C16YZ;
import X.C16Z1;
import X.C16Z7;
import X.C20838916Zs;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS93S0200000_42;
import android.os.Bundle;
import android.os.Handler;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.GamePromotePublishModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.services.publish.TopicListData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class GamePromotePublishExtension extends AbsAVPublishAnchorMobCommonExtension<GamePromotePublishModel> {
    public C16Z7 a;
    public AVPublishExtensionComponent b;
    public AnchorPublishStruct c;
    public AVPublishContentType d;
    public Anchor e;
    public String f = "";
    public final Lazy g = LazyKt__LazyJVMKt.lazy((GamePromotePublishExtension$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.GamePromotePublishExtension$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GamePromotePublishExtension$handler$2_invoke");
            return transmitHandler;
        }
    });
    public boolean h;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "GamePromotePublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new GamePromotePublishModel();
    }

    public final CommerceModel LIZ() {
        CommerceModel commerceModel;
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            return new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        return commerceModel;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        Integer numValueOf;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        C16Z7 c16z7 = this.a;
        Integer numValueOf2 = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
        } else {
            i = 8;
        }
        c16z7.setVisibility(i);
        if (zShouldShowAnchorExtension && !this.h) {
            this.h = true;
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            AnchorPublishStruct anchorPublishStruct = this.c;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            } else {
                numValueOf = null;
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
            AnchorPublishStruct anchorPublishStruct2 = this.c;
            if (anchorPublishStruct2 != null && anchorPublishStruct2.getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
                C16Z1.LIZ.LJII(getExtensionMisc(), this.d, this.c, "unique");
                C16Z1.LJIIIIZZ(getExtensionMisc(), this.d, "unique");
            }
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchor show: ");
            AnchorPublishStruct anchorPublishStruct3 = this.c;
            if (anchorPublishStruct3 != null) {
                numValueOf2 = Integer.valueOf(anchorPublishStruct3.getType());
            }
            sb.append(numValueOf2);
            ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        List<AnchorPublishStruct> listLJ;
        C16YZ publishExtensionDataContainer;
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLJ2;
        Integer numValueOf;
        AVPublishContentType aVPublishContentType = this.d;
        AVPublishContentType aVPublishContentType2 = AVPublishContentType.EditAweme;
        if (aVPublishContentType != aVPublishContentType2) {
            ALog.d(FunctoolsKt.LIZIZ(this), "current content type is not edit aweme");
            return false;
        }
        if (this.e != null) {
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initial anchor type == ");
            Anchor anchor = this.e;
            if (anchor != null) {
                numValueOf = Integer.valueOf(anchor.getType());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALog.d(strLIZIZ, StringBuilderCache.release(sb));
            Anchor anchor2 = this.e;
            if (anchor2 == null || anchor2.getType() != AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
                return false;
            }
            return true;
        }
        if (AppContextManager.INSTANCE.isDouyinLite() || this.d != aVPublishContentType2 || (((publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer()) != null && publishExtensionDataContainer.yB()) || getExtensionMisc().getTransMicroAppInfo() != null || (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) == null || (listLJ2 = iAnchorListManagerLJIIIIZZ.LJ(getExtensionMisc())) == null || listLJ2.size() <= 0 || listLJ2.get(0).getType() != AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE())) {
            if (Intrinsics.areEqual(getExtensionMisc().getExtensionDataRepo().isJingxuanAnchorAdd().getValue(), Boolean.TRUE)) {
                return false;
            }
            IAnchorListManager iAnchorListManagerLJIIIIZZ2 = AnchorListService.LJIIIIZZ();
            if (iAnchorListManagerLJIIIIZZ2 != null && (listLJ = iAnchorListManagerLJIIIIZZ2.LJ(getExtensionMisc())) != null) {
                Iterator<T> it = listLJ.iterator();
                while (it.hasNext()) {
                    if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
                        return true;
                    }
                }
            }
            ALog.d(FunctoolsKt.LIZIZ(this), "list do not have game anchor");
            return false;
        }
        ALog.d(FunctoolsKt.LIZIZ(this), "exist GoodsAnchor");
        return false;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onStickyAnchor(final C1030040cnn c1030040cnn) {
        if (c1030040cnn == null) {
            return;
        }
        EventBus.getDefault().removeStickyEvent(c1030040cnn);
        ((Handler) this.g.getValue()).post(new Runnable() { // from class: X.16ZZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onAsyncAnchor(new C16YH(c1030040cnn.LIZ));
            }
        });
    }

    public final void LIZJ(boolean z) {
        C16Z7 c16z7 = null;
        if (z) {
            C16Z7 c16z72 = this.a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            c16z72.setAlpha(1.0f);
            C16Z7 c16z73 = this.a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.setEnable(true);
            C16Z7 c16z74 = this.a;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z74;
            }
            c16z7.getLeftDrawableView().setEnabled(true);
            return;
        }
        C16Z7 c16z75 = this.a;
        if (c16z75 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z75 = null;
        }
        c16z75.setAlpha(0.5f);
        C16Z7 c16z76 = this.a;
        if (c16z76 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z76 = null;
        }
        c16z76.setEnable(false);
        C16Z7 c16z77 = this.a;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z77;
        }
        c16z7.getLeftDrawableView().setEnabled(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddTopicEvent(C20838916Zs c20838916Zs) {
        TopicListData topicListData;
        List<TopicData> topicList;
        String strRelease = "";
        if (c20838916Zs != null && (topicListData = c20838916Zs.LIZ) != null && (topicList = topicListData.getTopicList()) != null) {
            IPublishService.IPublishDataContainer publishDataContainer = getExtensionMisc().getPublishDataContainer();
            if (publishDataContainer != null) {
                publishDataContainer.addTopicToPublish(topicList);
            }
            for (Object obj : topicList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(obj);
                sb.append(", ");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receive publishTopicEvent, topList = [");
        sb2.append(strRelease);
        sb2.append(']');
        ALog.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncAnchor(C16YH c16yh) {
        AnchorTransData anchorTransData;
        Integer source = null;
        if (c16yh != null && (anchorTransData = c16yh.LIZ) != null && anchorTransData.getBusinessType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().setValue(new AnchorTransData("user_click", anchorTransData.getBusinessType(), anchorTransData.getAnchorContent(), anchorTransData.getTitle(), anchorTransData.getAnchorTag(), anchorTransData.getSource(), anchorTransData.getId(), anchorTransData.getAnchorIcon(), null));
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive anchorEvent, anchor=");
            sb.append(c16yh.LIZ);
            sb.append(", anchorSource=");
            AnchorTransData anchorTransData2 = c16yh.LIZ;
            if (anchorTransData2 != null) {
                source = anchorTransData2.getSource();
            }
            sb.append(source);
            ALog.i(strLIZIZ, StringBuilderCache.release(sb));
            C16Z1.LJI(anchorTransData, getExtensionMisc(), this.d, this.c);
        }
    }

    public final void LIZIZ(AnchorTransData anchorTransData) {
        int iIntValue;
        CommerceModel commerceModelLIZ = LIZ();
        if (anchorTransData != null) {
            Anchor anchor = commerceModelLIZ.getAnchor();
            if (anchor == null) {
                anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModelLIZ.setAnchor(anchor);
            Anchor anchor2 = commerceModelLIZ.getAnchor();
            if (anchor2 != null) {
                anchor2.setType(anchorTransData.getBusinessType());
                anchor2.setContent(anchorTransData.getAnchorContent());
                anchor2.setTitle(anchorTransData.getTitle());
                anchor2.setTag(anchorTransData.getAnchorTag());
                anchor2.setId(anchorTransData.getId());
                anchor2.setIcon(anchorTransData.getAnchorIcon());
                Integer source = anchorTransData.getSource();
                if (source != null) {
                    iIntValue = source.intValue();
                } else {
                    iIntValue = 1;
                }
                anchor2.setSource(iIntValue);
                anchor2.setSilentAdd(anchorTransData.isSilentAdd());
                anchor2.setFrom(anchorTransData.getFrom());
            }
        }
        C16YZ publishExtensionDataContainer = getExtensionMisc().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            publishExtensionDataContainer.setCommerceModel(commerceModelLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        AnchorPublishStruct anchorPublishStruct;
        List<AnchorPublishStruct> anchorList;
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        EventBusWrapper.register(this);
        this.b = component;
        this.d = contentType;
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        C16Z7 c16z7 = null;
        if (iAnchorListManagerLJIIIIZZ != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            anchorPublishStruct = (AnchorPublishStruct) next;
        } else {
            anchorPublishStruct = null;
        }
        this.c = anchorPublishStruct;
        this.f = extensionMisc.getAwemeId();
        this.e = LIZ().getAnchor();
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C16Z7 c16z72 = new C16Z7(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c16z72, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c16z72.setGravity(16);
        c16z72.setOrientation(0);
        c16z72.setVisibility(8);
        c16z72.LJII(this.c);
        this.a = c16z72;
        if (!shouldShowAnchorExtension()) {
            return;
        }
        extensionMisc.getExtensionDataRepo().getAnchorState().setValue(Boolean.TRUE);
        extensionMisc.getExtensionDataRepo().getAnchorState().observe(component, new C0K3E(new ALambdaS926S0100000_42(this, 490)));
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS93S0200000_42(this, extensionMisc, 11));
        refreshAnchorShow();
        C16Z7 c16z73 = this.a;
        if (c16z73 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z73;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16z7, new ACListenerS79S0100000_42(this, 71));
    }
}
