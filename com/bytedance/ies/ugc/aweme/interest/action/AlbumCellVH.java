package com.bytedance.ies.ugc.aweme.interest.action;

import X.C1078580e45;
import X.C2180391AEw;
import X.C2226908hE;
import X.InterfaceC2180351AEs;
import Y.ACListenerS22S0200000_9;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumInfo;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes2.dex */
public final class AlbumCellVH extends RecyclerView.ViewHolder implements InterfaceC2180351AEs<AlbumInfo> {
    public final Map<String, String> a;
    public final Context b;
    public final SmartImageView c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public AlbumInfo g;
    public final int h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.InterfaceC2180351AEs
    public final void unbind() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumCellVH(View itemView, Map<String, String> mobParams) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.a = mobParams;
        Context context = itemView.getContext();
        this.b = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg__res_0x7f0a544d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1i0_res_0x7f0ab328);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2h2_res_0x7f0ab94d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = (ScreenUtils.INSTANCE.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS310S0000000_13.get$arr$(36));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS840S0100000_9(this, 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS22S0200000_9(itemView, this, 0));
    }

    @Override // X.InterfaceC2180351AEs
    public final void d(AlbumInfo albumInfo, int i, C1078580e45 query, C2180391AEw<AlbumInfo, ?, ?> manager) {
        Boolean boolValueOf;
        boolean z;
        C2226908hE c2226908hELIZIZ;
        ImageUrlStruct coverImg;
        AlbumInfo data = albumInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.g = data;
        ViewExtensionsKt.makeGone(this.d);
        TextView textView = this.f;
        AlbumInfo albumInfo2 = this.g;
        String albumName = null;
        if (albumInfo2 != null) {
            boolValueOf = Boolean.valueOf(albumInfo2.isParticipated());
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        ViewExtentionKt.LIZIZ(textView, z);
        IMExtKt.setHeight(this.c, this.h);
        AlbumInfo albumInfo3 = this.g;
        if (albumInfo3 != null && (coverImg = albumInfo3.getCoverImg()) != null) {
            c2226908hELIZIZ = HorizonModelHelper.LIZIZ(coverImg, false);
        } else {
            c2226908hELIZIZ = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZIZ);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        int i2 = this.h;
        lightenImageRequestBuilderLoad.resize(i2, i2);
        lightenImageRequestBuilderLoad.into(this.c);
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        lightenImageRequestBuilderLoad.circle(((CircleOptions.Builder) value).build());
        lightenImageRequestBuilderLoad.callerId("interest_album");
        lightenImageRequestBuilderLoad.display((ImageDisplayListener) this.j.getValue());
        TextView textView2 = this.e;
        AlbumInfo albumInfo4 = this.g;
        if (albumInfo4 != null) {
            albumName = albumInfo4.getAlbumName();
        }
        textView2.setText(albumName);
    }
}
