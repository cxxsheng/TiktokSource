package com.bytedance.bdp.app.onecard.view;

import X.C19836412cZ;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;

/* loaded from: classes35.dex */
public interface OneCardViewService extends IBdpService {
    ImageInterceptor createLynxImageInterceptor(Uri uri);

    C19836412cZ createOneCardView(Context context, LynxViewBuilder lynxViewBuilder, LynxViewClient lynxViewClient, ImageInterceptor imageInterceptor);
}
