package com.ss.android.ugc.aweme.search.videoaidesc;

import X.C0Z8X;
import X.C2190508bM;
import X.C850710XIs;
import X.InterfaceC1214770hbk;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.search.BasicPrefixStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoAiDesc;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class VideoAiDescHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final MaxLinesEllipsizeEndTextView view, final VideoAiDesc videoAiDesc, final int i, final Function0 function0) {
        final String descIcon;
        Bitmap bitmapLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(videoAiDesc, "videoAiDesc");
        final String desc = videoAiDesc.getDesc();
        if (desc == null) {
            desc = "";
        }
        view.setText(desc);
        if (desc.length() > 0) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        if (C0Z8X.LIZ(view.getContext())) {
            BasicPrefixStruct prefix = videoAiDesc.getPrefix();
            if (prefix != null) {
                descIcon = prefix.getDescIconDark();
            } else {
                return;
            }
        } else {
            BasicPrefixStruct prefix2 = videoAiDesc.getPrefix();
            if (prefix2 != null) {
                descIcon = prefix2.getDescIcon();
            } else {
                return;
            }
        }
        if (descIcon != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.search.videoaidesc.VideoAiDescHelper$bindVideoAiDesc$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    Integer descIconWidth;
                    int height;
                    Integer descIconHeight;
                    Bitmap bitmap2 = bitmap;
                    Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                    MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = view;
                    String str = desc;
                    int iIntValue = i;
                    final Function0<Unit> function02 = function0;
                    BasicPrefixStruct prefix3 = videoAiDesc.getPrefix();
                    Integer num = null;
                    if (prefix3 == null || (descIconWidth = prefix3.getDescIconWidth()) == null || descIconWidth.intValue() <= 0) {
                        descIconWidth = null;
                    }
                    BasicPrefixStruct prefix4 = videoAiDesc.getPrefix();
                    if (prefix4 != null && (descIconHeight = prefix4.getDescIconHeight()) != null && descIconHeight.intValue() > 0) {
                        num = descIconHeight;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    int iLIZJ = C850710XIs.LIZJ(iIntValue);
                    if (descIconWidth != null) {
                        height = C850710XIs.LIZJ(descIconWidth.intValue());
                    } else {
                        height = (int) (((iLIZJ * 1.0f) / bitmap2.getHeight()) * bitmap2.getWidth());
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, height, iLIZJ, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    C2190508bM c2190508bM = new C2190508bM(new BitmapDrawable(maxLinesEllipsizeEndTextView.getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap), 2);
                    c2190508bM.a = C850710XIs.LIZJ(8);
                    c2190508bM.getDrawable().setBounds(0, 0, height, iLIZJ);
                    spannableStringBuilder.append((CharSequence) "I");
                    if (function02 != null) {
                        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0Y2M
                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                function02.invoke();
                            }
                        }, 0, 1, 17);
                    }
                    spannableStringBuilder.setSpan(c2190508bM, 0, 1, 17);
                    spannableStringBuilder.append((CharSequence) str);
                    maxLinesEllipsizeEndTextView.setText(spannableStringBuilder);
                    ViewExtensionsKt.LJIIIIZZ(maxLinesEllipsizeEndTextView);
                    return Unit.INSTANCE;
                }
            };
            final Uri uri = Uri.parse(descIcon);
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null && (bitmapLIZJ = interfaceC1214770hbkLIZ.LIZJ(uri)) != null && !bitmapLIZJ.isRecycled()) {
                Bitmap bitmapCopy = bitmapLIZJ.copy(bitmapLIZJ.getConfig(), bitmapLIZJ.isMutable());
                Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                function1.invoke(bitmapCopy);
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLIZJ.with(context);
                lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.0Y2Y
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            Function1<Bitmap, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(bitmap);
                            }
                            InterfaceC1214770hbk interfaceC1214770hbkLIZ2 = Lighten.LIZ();
                            if (interfaceC1214770hbkLIZ2 != null) {
                                interfaceC1214770hbkLIZ2.LJ(bitmap, uri);
                            }
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        StackTraceElement[] stackTrace;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("url", descIcon);
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, String.valueOf(message));
                            if (th != null) {
                                stackTrace = th.getStackTrace();
                            } else {
                                stackTrace = null;
                            }
                            Result.m1866constructorimpl(jSONObject.put("error_stack", String.valueOf(stackTrace)));
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.videoaidesc.VideoAiDescHelper$loadBitmap$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                        C1185030gpm.LIZJ("search_video_ai_desc_icon_failed", jSONObject, null, null);
                    }
                });
            }
        }
    }
}
