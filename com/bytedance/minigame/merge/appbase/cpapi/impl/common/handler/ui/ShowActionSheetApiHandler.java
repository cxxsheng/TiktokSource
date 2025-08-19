package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsShowActionSheetApiHandler;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class ShowActionSheetApiHandler extends AbsShowActionSheetApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowActionSheetApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsShowActionSheetApiHandler
    public void handleApi(AbsShowActionSheetApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONArray jSONArray = paramParser.itemList;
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
        BaseOperateResult baseOperateResultShowActionSheet = ((BasicUiService) getContext().getService(BasicUiService.class)).showActionSheet(apiInvokeInfo.getJsonParams().toString(), (String[]) Arrays.copyOf(array, array.length, String[].class), new BdpShowActionSheetCallback() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowActionSheetApiHandler$handleApi$result$1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback
            public final void onItemClick(int i2) {
                if (i2 < 0) {
                    this.this$0.callbackUserCancel();
                    return;
                }
                ShowActionSheetApiHandler showActionSheetApiHandler = this.this$0;
                AbsShowActionSheetApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsShowActionSheetApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.tapIndex(Integer.valueOf(i2));
                showActionSheetApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
        if (!baseOperateResultShowActionSheet.isSuccess()) {
            callbackData(buildCommonError(baseOperateResultShowActionSheet));
        }
    }
}
