package com.ss.android.ugc.aweme.socialnotice.listener;

import X.C2242231Cig;
import X.InterfaceC2242271Cik;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface INoticeMobParams extends InterfaceC2242271Cik, Serializable {
    public static final C2242231Cig Companion = new Object() { // from class: X.1Cig
    };

    String addToUrl(String str);

    void forEach(Function2<? super String, ? super String, Unit> function2);

    @Override // X.InterfaceC2242271Cik
    String get(String str);

    /* synthetic */ String getAccountType();

    /* synthetic */ String getActionType();

    /* synthetic */ String getContainGraph();

    /* synthetic */ String getEnterFrom();

    /* synthetic */ String getEnterMethod();

    Set<Map.Entry<String, String>> getEntrySet();

    String getEvent();

    /* synthetic */ String getFilterType();

    /* synthetic */ String getIsItemAuthor();

    Set<String> getKeys();

    /* synthetic */ String getPreviousPage();

    /* synthetic */ String getTabName();

    void insertParamsToBundle(Bundle bundle);

    void insertToBundle(Bundle bundle);

    void insertToBundle(Bundle bundle, String str);

    void insertToIntent(Intent intent);

    void insertToJson(JSONObject jSONObject);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ void onEventV3(String str);

    INoticeMobParams put(Uri uri);

    INoticeMobParams put(INoticeMobParams iNoticeMobParams);

    @Override // X.InterfaceC2242271Cik
    INoticeMobParams put(String str, String str2);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams put(String str, String str2, boolean z);

    INoticeMobParams put(Map<String, ? extends Object> map);

    INoticeMobParams put(JSONObject jSONObject);

    INoticeMobParams remove(String str);

    /* synthetic */ INoticeMobParams setAccountType(String str);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams setAccountType(String str, boolean z);

    /* synthetic */ INoticeMobParams setActionType(String str);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams setActionType(String str, boolean z);

    /* synthetic */ INoticeMobParams setContainGraph(String str);

    /* synthetic */ INoticeMobParams setEnterFrom(String str);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams setEnterFrom(String str, boolean z);

    /* synthetic */ INoticeMobParams setEnterMethod(String str);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams setEnterMethod(String str, boolean z);

    INoticeMobParams setEvent(String str);

    /* synthetic */ INoticeMobParams setFilterType(String str);

    /* synthetic */ INoticeMobParams setIsItemAuthor(String str);

    /* synthetic */ INoticeMobParams setPreviousPage(String str);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams setPreviousPage(String str, boolean z);

    /* synthetic */ INoticeMobParams setTabName(String str);

    @Override // X.InterfaceC2242271Cik
    /* synthetic */ INoticeMobParams setTabName(String str, boolean z);

    int size();

    JSONObject toJson();

    Map<String, String> toMap();

    INoticeMobParams tryPut(INoticeMobParams iNoticeMobParams);

    @Override // X.InterfaceC2242271Cik
    INoticeMobParams tryPut(String str, String str2);
}
