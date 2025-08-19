package com.tt.miniapp.modal;

import X.AbstractC1809120x4N;
import X.C1809130x4O;
import X.C1809140x4P;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class ShowActionSheetApiHandler extends AbstractC1809120x4N {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowActionSheetApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1809120x4N
    public void handleApi(C1809130x4O paramParser, ApiInvokeInfo apiInvokeInfo) {
        BaseOperateResult baseOperateResultShowActionSheet;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONArray jSONArray = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.itemList");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        if (arrayList.size() <= 0) {
            callbackEmptyList();
            return;
        }
        if (arrayList.size() > 6) {
            callbackTooMuchItems();
            return;
        }
        Object[] array = arrayList.toArray(new Object[0]);
        String[] strArray = (String[]) Arrays.copyOf(array, array.length, String[].class);
        if (ShowModalV2Experiment.INSTANCE.getEnable()) {
            ShowActionSheetHelper showActionSheetHelper = ShowActionSheetHelper.INSTANCE;
            BdpAppContext context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = apiInvokeInfo.getJsonParams().toString();
            Intrinsics.checkNotNullExpressionValue(strArray, "strArray");
            baseOperateResultShowActionSheet = showActionSheetHelper.show(context, string, strArray, paramParser.LIZJ, paramParser.LIZLLL, new BdpShowActionSheetCallback() { // from class: com.tt.miniapp.modal.ShowActionSheetApiHandler$handleApi$result$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback
                public final void onItemClick(int i2) {
                    if (i2 < 0) {
                        this.this$0.callbackUserCancel();
                        return;
                    }
                    ShowActionSheetApiHandler showActionSheetApiHandler = this.this$0;
                    C1809140x4P c1809140x4P = new C1809140x4P();
                    c1809140x4P.LIZ.put("tapIndex", Integer.valueOf(i2));
                    showActionSheetApiHandler.callbackOk(c1809140x4P.LIZ);
                }
            });
        } else {
            baseOperateResultShowActionSheet = ((BasicUiService) getContext().getService(BasicUiService.class)).showActionSheet(apiInvokeInfo.getJsonParams().toString(), strArray, paramParser.LIZJ, paramParser.LIZLLL, new BdpShowActionSheetCallback() { // from class: com.tt.miniapp.modal.ShowActionSheetApiHandler$handleApi$result$2
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback
                public final void onItemClick(int i2) {
                    if (i2 < 0) {
                        this.this$0.callbackUserCancel();
                        return;
                    }
                    ShowActionSheetApiHandler showActionSheetApiHandler = this.this$0;
                    C1809140x4P c1809140x4P = new C1809140x4P();
                    c1809140x4P.LIZ.put("tapIndex", Integer.valueOf(i2));
                    showActionSheetApiHandler.callbackOk(c1809140x4P.LIZ);
                }
            });
        }
        if (!baseOperateResultShowActionSheet.isSuccess()) {
            callbackData(buildCommonError(baseOperateResultShowActionSheet));
        }
    }
}
