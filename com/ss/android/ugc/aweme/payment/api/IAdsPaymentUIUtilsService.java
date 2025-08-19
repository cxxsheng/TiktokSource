package com.ss.android.ugc.aweme.payment.api;

import X.C1681230tk6;
import X.InterfaceC1693040u39;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public interface IAdsPaymentUIUtilsService {
    void LIZ(Context context, Bitmap bitmap, int i, int i2, Function1<? super BitmapDrawable, Unit> function1);

    void LIZIZ(Function1 function1, Bitmap bitmap);

    void LIZJ(Aweme aweme, FragmentActivity fragmentActivity, C1681230tk6 c1681230tk6, String str, String str2, String str3, InterfaceC1693040u39 interfaceC1693040u39, Map<String, String> map, Object obj, CampaignAdExtra campaignAdExtra, Function1<? super Boolean, Unit> function1);
}
