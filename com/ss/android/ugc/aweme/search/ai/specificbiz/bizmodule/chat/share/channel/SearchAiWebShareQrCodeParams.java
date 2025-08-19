package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.C1090390eN8;
import X.C1094200eTH;
import X.C1214020haX;
import X.C20650815kd;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.WebShareQrCodeParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class SearchAiWebShareQrCodeParams extends ShareQrCodeParams {
    public static final C1094200eTH Companion = new Object() { // from class: X.0eTH
    };
    public static final int imageBottomPadding = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static int mayRedoScreenShot = -1;
    public RecyclerView LIZ;
    public Bitmap LIZIZ;

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return WebShareQrCodeParams.INSTANCE.LJIIJ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Bitmap LJIILIIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) throws Resources.NotFoundException {
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        final Activity context = config.getContext();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709e1);
        byte[] byteArray = sharePackage.getExtras().getByteArray("bitmap_key");
        RecyclerView recyclerView = null;
        if (byteArray != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, 0, byteArray.length);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
        }
        this.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
            final Integer numValueOf = Integer.valueOf(dimensionPixelOffset);
            RecyclerView.Adapter<C1214020haX> adapter = new RecyclerView.Adapter<C1214020haX>(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, numValueOf) { // from class: X.0haW
                public final Integer a;
                public final Context b;
                public final Bitmap c;
                public final int d;
                public final int e;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.d;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(this.b, null, 6, 0);
                    return new RecyclerView.ViewHolder(duxRadiusImageView) { // from class: X.0haX
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(duxRadiusImageView);
                            Intrinsics.checkNotNullParameter(duxRadiusImageView, "itemView");
                        }
                    };
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    Bitmap bitmap;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    int i2 = this.e;
                    int i3 = i2 * i;
                    int iMin = Math.min(i2, this.c.getHeight() - i3);
                    try {
                        bitmap = this.c;
                    } catch (OutOfMemoryError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.scr.ima.lon44", "obivhol", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("out of memory error, mLargeBmp.width = ");
                        sb.append(this.c.getWidth());
                        sb.append(" mLargeBmp.height = ");
                        sb.append(this.c.getHeight());
                        sb.append(" offset = ");
                        sb.append(i3);
                        sb.append(" height = ");
                        sb.append(iMin);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                        CachalotALog.LIZJ("LongImageAdapter", StringBuilderCache.release(sb), null);
                    }
                    if (bitmap != null && !bitmap.isRecycled()) {
                        Bitmap bitmap2 = this.c;
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, i3, bitmap2.getWidth(), iMin);
                        View view = holder.itemView;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.widget.DuxRadiusImageView");
                        DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) view;
                        Integer num = this.a;
                        if (num != null) {
                            float fIntValue = num.intValue();
                            int i4 = this.d;
                            if (i4 == 1) {
                                duxRadiusImageView.LJ(fIntValue, fIntValue, fIntValue, fIntValue);
                            } else if (i == 0) {
                                duxRadiusImageView.LJ(fIntValue, fIntValue, 0.0f, 0.0f);
                            } else if (i == i4 - 1) {
                                duxRadiusImageView.LJ(0.0f, 0.0f, fIntValue, fIntValue);
                            }
                        }
                        duxRadiusImageView.setAdjustViewBounds(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, new ViewGroup.LayoutParams(-1, -2));
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                            duxRadiusImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    }
                }

                {
                    int height;
                    Intrinsics.checkNotNullParameter(context, "ctx");
                    Intrinsics.checkNotNullParameter(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, "largeBmp");
                    this.a = numValueOf;
                    this.b = context;
                    this.c = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                    int iLIZ = C1783980wPp.LIZJ.LIZ();
                    this.e = iLIZ;
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight() % iLIZ == 0) {
                        height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight() / iLIZ;
                    } else {
                        height = (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight() / iLIZ) + 1;
                    }
                    this.d = height;
                }
            };
            recyclerView = new RecyclerView(context);
            recyclerView.setPadding(0, 0, 0, imageBottomPadding + dimensionPixelOffset);
            recyclerView.setClipToPadding(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(adapter);
        }
        this.LIZ = recyclerView;
        return recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        SearchAiShareQrCodeDialog searchAiShareQrCodeDialog = new SearchAiShareQrCodeDialog(config.getContext(), config, c1090390eN8);
        config.getDymModel().setDialog(searchAiShareQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(searchAiShareQrCodeDialog);
        c1090390eN8.LIZJ();
        config.getQrShowInfo().setQrDataLoadFinish(true);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
        mayRedoScreenShot = 0;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
