package com.ss.android.ugc.aweme.im.service.service;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public interface IExternalContactSelectPanelService extends IIMContactSelectPanelService {
    void LIZ(SharePackage sharePackage, String str, Aweme aweme, boolean z, String str2, boolean z2, boolean z3, View view, String str3, String str4, String str5, Function2 function2, List list);

    boolean LIZIZ();

    void LIZJ(Context context, SharePackage sharePackage, String str, EnterRelationParams enterRelationParams, boolean z, Integer num, boolean z2, String str2, int i, Callback callback);
}
