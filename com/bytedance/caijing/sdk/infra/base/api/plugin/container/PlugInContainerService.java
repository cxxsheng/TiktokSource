package com.bytedance.caijing.sdk.infra.base.api.plugin.container;

import android.graphics.Bitmap;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.IPluginElementHelper;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface PlugInContainerService extends ICJService {
    IPluginElementHelper getElementHelper();

    JSONObject getFinanceRiskInfo(String str);

    IPluginH5StackHelper getH5ActivityStackHelper();

    IPluginJSBHelper getJSBHelper();

    void loadImage(String str, Function1<? super Bitmap, Unit> function1);

    void registerCJPayFinishAllH5Event(IEventCallback iEventCallback);

    void reportJSBInvoke(String str, String str2, boolean z, Map<String, String> map, String str3, String str4);

    void reportJSBResult(String str, String str2, boolean z, Map<String, ? extends Object> map, int i, String str3, long j, String str4, String str5);
}
