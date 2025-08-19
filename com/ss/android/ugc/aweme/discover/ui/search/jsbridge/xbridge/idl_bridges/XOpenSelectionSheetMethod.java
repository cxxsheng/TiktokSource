package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1018300cUr;
import X.C08S6;
import X.InterfaceC1018310cUs;
import Y.ACListenerS24S0300000_23;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.selection.DuxMultiSelectionPanelView;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class XOpenSelectionSheetMethod extends AbstractC1018300cUr implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 210));
    public DuxBasicPanel e;

    /* JADX WARN: Multi-variable type inference failed */
    public final DuxSingleSelectionPanelView LIZJ(InterfaceC1018310cUs interfaceC1018310cUs, FragmentActivity fragmentActivity, final CompletionBlock completionBlock) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = interfaceC1018310cUs.getList().iterator();
        while (true) {
            int i = 12;
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(new DuxSelectionPanelView.SelectionItemData(null, (String) it.next(), null == true ? 1 : 0, i));
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current Seclet: ");
        sb.append(interfaceC1018310cUs.getCurrentSelect());
        log.d("wangruiduan", StringBuilderCache.release(sb));
        DuxSingleSelectionPanelView duxSingleSelectionPanelView = new DuxSingleSelectionPanelView(0, 62, fragmentActivity, null, null, false, false);
        int iIntValue = 0;
        duxSingleSelectionPanelView.setItemMargin(duxSingleSelectionPanelView.dpToPx(12), 0, duxSingleSelectionPanelView.dpToPx(12), duxSingleSelectionPanelView.dpToPx(12));
        duxSingleSelectionPanelView.showDividers(true);
        duxSingleSelectionPanelView.setItems(arrayList);
        if (interfaceC1018310cUs.getCurrentSelect() != null && !Intrinsics.areEqual((Object) interfaceC1018310cUs.getCurrentSelect(), (Object) (-1))) {
            Number currentSelect = interfaceC1018310cUs.getCurrentSelect();
            if (currentSelect != null) {
                iIntValue = currentSelect.intValue();
            }
            duxSingleSelectionPanelView.select(iIntValue);
        }
        duxSingleSelectionPanelView.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: X.0cUp
            @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
            public final void onItemSelected(DuxSelectionPanelItemView view, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                CompletionBlock<InterfaceC1018290cUq> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1018290cUq.class);
                InterfaceC1018290cUq interfaceC1018290cUq = (InterfaceC1018290cUq) xBaseModelCreateXModel;
                interfaceC1018290cUq.setSheetType(1);
                interfaceC1018290cUq.setSelectIndex(Integer.valueOf(i2));
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                DuxBasicPanel duxBasicPanel = this.e;
                if (duxBasicPanel != null) {
                    duxBasicPanel.dismiss();
                }
            }
        });
        return duxSingleSelectionPanelView;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        FragmentActivity fragmentActivity;
        DuxSelectionPanelView duxSelectionPanelViewLIZJ;
        InterfaceC1018310cUs params = (InterfaceC1018310cUs) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) this.d.getValue();
        Drawable drawable = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            DuxBasicPanel duxBasicPanel = this.e;
            if (duxBasicPanel != null && duxBasicPanel.isVisible()) {
                return;
            }
            Number sheetType = params.getSheetType();
            if (!Intrinsics.areEqual((Object) sheetType, (Object) 1) && Intrinsics.areEqual((Object) sheetType, (Object) 2)) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = params.getList().iterator();
                while (true) {
                    int i = 12;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        arrayList.add(new DuxSelectionPanelView.SelectionItemData(drawable, (String) it.next(), false ? 1 : 0, i));
                    }
                }
                DuxSelectionPanelView duxMultiSelectionPanelView = new DuxMultiSelectionPanelView(fragmentActivity);
                duxMultiSelectionPanelView.setItemMargin(duxMultiSelectionPanelView.dpToPx(12), 0, duxMultiSelectionPanelView.dpToPx(12), duxMultiSelectionPanelView.dpToPx(12));
                duxMultiSelectionPanelView.showDividers(true);
                duxMultiSelectionPanelView.setItems(arrayList);
                List<Number> multiSelect = params.getMultiSelect();
                if (multiSelect != null) {
                    Iterator<T> it2 = multiSelect.iterator();
                    while (it2.hasNext()) {
                        duxMultiSelectionPanelView.select(((Number) it2.next()).intValue());
                    }
                }
                C08S6 c08s6 = new C08S6(fragmentActivity);
                c08s6.getBtnNegative().setText("取消");
                c08s6.getBtnPositive().setText("确定");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08s6.getBtnNegative(), new ACListenerS40S0100000_2(this, 1883));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08s6.getBtnPositive(), new ACListenerS24S0300000_23(duxMultiSelectionPanelView, this, callback, 4));
                DuxSelectionPanelView.LIZIZ(duxMultiSelectionPanelView, c08s6);
                duxSelectionPanelViewLIZJ = duxMultiSelectionPanelView;
            } else {
                duxSelectionPanelViewLIZJ = LIZJ(params, fragmentActivity, callback);
            }
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
            String title = params.getTitle();
            if (title == null) {
                title = "";
            }
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, title, null, null, 6, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 1884));
            builder.header(basicPanelDefaultHeader);
            builder.content(duxSelectionPanelViewLIZJ);
            builder.useToneBg(true);
            DuxBasicPanel duxBasicPanelBuild = builder.build();
            this.e = duxBasicPanelBuild;
            duxBasicPanelBuild.show(fragmentActivity.getSupportFragmentManager(), "");
        }
    }
}
