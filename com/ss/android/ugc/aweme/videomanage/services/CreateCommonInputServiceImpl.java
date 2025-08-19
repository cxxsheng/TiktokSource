package com.ss.android.ugc.aweme.videomanage.services;

import X.InterfaceC1902580zV7;
import X.InterfaceC838690WoS;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.ttnet.INetworkApi;
import com.ixigua.create.protocol.common.ICreateCommonInputService;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.videomanage.interceptor.XGCommonParamsInterceptor;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CreateCommonInputServiceImpl implements ICreateCommonInputService {
    public static final CreateCommonInputServiceImpl INSTANCE = new CreateCommonInputServiceImpl();

    @Override // com.ixigua.create.protocol.common.ICreateCommonInputService
    public InterfaceC838690WoS getNavAdapter() {
        return new InterfaceC838690WoS() { // from class: X.0Gli
            @Override // X.InterfaceC838690WoS
            public final void LIZ() {
            }

            @Override // X.InterfaceC838690WoS
            public final Context getApplication() {
                Application application = C2317371Fga.LIZ;
                Intrinsics.checkNotNullExpressionValue(application, "application");
                return application;
            }

            @Override // X.InterfaceC838690WoS
            public final String LIZJ(Context context) {
                String string;
                Intent intent;
                Bundle extras;
                if (context != null) {
                    Activity activityLIZ = C421590GYg.LIZ(context);
                    if (activityLIZ != null && (intent = activityLIZ.getIntent()) != null && (extras = intent.getExtras()) != null) {
                        string = extras.getString("key_extra_string_info");
                    } else {
                        string = null;
                    }
                    String string2 = JSONObjectProtectorUtils.getString(new JSONObject(string), "xigua_uid");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                return "";
            }

            @Override // X.InterfaceC838690WoS
            public final void showToast(Context context, String text) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(text, "text");
                CreativeStyleToastFactory.LIZLLL(context, text, CreativeStyleToastFactory.ToastScene.PUBLISH);
            }

            @Override // X.InterfaceC838690WoS
            public final void LIZIZ(long j, FragmentActivity fragmentActivity) {
                if (fragmentActivity != null) {
                    Intent intent = fragmentActivity.getIntent();
                    if (intent == null) {
                        intent = new Intent();
                    }
                    intent.putExtra("enter_from", fragmentActivity.getIntent().getStringExtra("enter_from"));
                    intent.putExtra("extra_info", fragmentActivity.getIntent().getStringExtra("extra_info"));
                    intent.putExtra("item_id", j);
                    C756900Tfp.LIZ().LJJIIJ(fragmentActivity, intent);
                }
            }
        };
    }

    @Override // com.ixigua.create.protocol.common.ICreateCommonInputService
    public InterfaceC1902580zV7 getNetworkAdapter() {
        return new InterfaceC1902580zV7() { // from class: X.0zV6
            @Override // X.InterfaceC1902580zV7
            public final void LIZ() {
            }

            @Override // X.InterfaceC1902580zV7
            public final String executeGet(String str) {
                if (!StringUtils.isEmpty(str)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
                    String baseUrl = (String) url.first;
                    String str2 = (String) url.second;
                    InterfaceC1902580zV7 interfaceC1902580zV7LIZIZ = C1345780l13.LIZIZ();
                    Intrinsics.checkExpressionValueIsNotNull(baseUrl, "baseUrl");
                    INetworkApi iNetworkApi = (INetworkApi) interfaceC1902580zV7LIZIZ.LIZIZ(INetworkApi.class, baseUrl);
                    LinkedList linkedList = new LinkedList();
                    if (iNetworkApi != null) {
                        Call<String> callDoGet = iNetworkApi.doGet(true, -1, str2, linkedHashMap, linkedList, null);
                        Intrinsics.checkExpressionValueIsNotNull(callDoGet, "netWorkApi.doGet(true, m…Map, headers_inner, null)");
                        return callDoGet.execute().body();
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1902580zV7
            public final Object LIZIZ(Class api, String baseUrl) {
                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(api, "api");
                C0GH8 c0gh8 = new C0GH8(0);
                c0gh8.LIZ = true;
                c0gh8.LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(new XGCommonParamsInterceptor());
                return CreativeNetworkFactory.LIZ(baseUrl, api, 1303, c0gh8);
            }
        };
    }
}
