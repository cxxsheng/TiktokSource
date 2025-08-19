package com.ss.android.ugc.aweme.im.business.danmuemojipage;

import X.C08RW;
import Y.ACListenerS3S0201000_4;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.emoji.bean.ImageStruct;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji.DanmuEmojiResManager;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DanmuEmojiListAdapter extends RecyclerView.Adapter<C08RW> {
    public final Function1<Integer, Unit> a;
    public final Lazy b;
    public int c;
    public boolean d;
    public final String e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.b.getValue()).size();
    }

    public final BackgroundImage LLLLIL() {
        return (BackgroundImage) CollectionsKt___CollectionsKt.getOrNull((List) this.b.getValue(), this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DanmuEmojiListAdapter(Function1<? super Integer, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.a = onItemClick;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(532));
        this.d = true;
        this.e = "pay_load_update_select_status";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1764, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08RW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int iRoundToInt;
        int iRoundToInt2;
        String url;
        GradientDrawable gradientDrawable;
        boolean z2;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Object objCreateFailure2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        C08RW holder = (C08RW) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS3S0201000_4(i, this, holder, 15));
        if (this.c == i || (i == 0 && this.d)) {
            z = true;
        } else {
            z = false;
        }
        BackgroundImage danmuEmoji = (BackgroundImage) ((List) this.b.getValue()).get(i);
        Intrinsics.checkNotNullParameter(danmuEmoji, "danmuEmoji");
        ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
        if (danmuEmoji.getPreviewImage() != null) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = holder.c;
        }
        layoutParams.width = iRoundToInt;
        if (danmuEmoji.getPreviewImage() != null) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = holder.d;
        }
        layoutParams.height = iRoundToInt2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, layoutParams);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(holder.a);
        DanmuEmojiResManager danmuEmojiResManager = DanmuEmojiResManager.LIZ;
        ImageStruct previewImage = danmuEmoji.getPreviewImage();
        Object obj = null;
        if (previewImage != null) {
            url = previewImage.getUrl();
        } else {
            url = null;
        }
        danmuEmojiResManager.getClass();
        frescoLoadParams.LIZLLL = DanmuEmojiResManager.LIZIZ(url);
        frescoLoadParams.LJJIIZ = ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.__res_0x7f082727);
        frescoLoadParams.setCallerId("im_danmu_emoji_style_img");
        frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.091l
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                String message;
                super.onFailure(str, th);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str2 = C1848800y6N.LIZ;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                C1848800y6N.LJJJI("style_img", String.valueOf(message), 0, Long.valueOf(jCurrentTimeMillis2));
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                super.onFinalImageSet(str, obj2, animatable);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str2 = C1848800y6N.LIZ;
                C1848800y6N.LJJJI("style_img", null, 1, Long.valueOf(jCurrentTimeMillis2));
            }
        });
        ImFrescoHelper.loadFresco(frescoLoadParams);
        Drawable background = holder.b.getBackground();
        if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
        } else {
            gradientDrawable = null;
        }
        String selectBGColor = DanmuEmojiSetting.LIZ().getSelectBGColor();
        if (selectBGColor != null && selectBGColor.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str = "00000000";
        if (z2) {
            selectBGColor = "00000000";
        }
        if (gradientDrawable != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(selectBGColor);
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.danmuemojipage.dan14", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF5F0");
            }
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        String selectBorderColor = DanmuEmojiSetting.LIZ().getSelectBorderColor();
        if (selectBorderColor != null && selectBorderColor.length() != 0) {
            str = selectBorderColor;
        }
        if (gradientDrawable != null) {
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(str);
                objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb2)));
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.danmuemojipage.dan14", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            Integer num2 = (Integer) obj;
            if (num2 != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = num2.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FD7A7A");
            }
            gradientDrawable.setStroke(iRoundToInt3, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        }
        if (z) {
            holder.b.setVisibility(0);
        } else {
            holder.b.setVisibility(4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C08RW holder = (C08RW) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        if ((payloads.get(0) instanceof String) && Intrinsics.areEqual(payloads.get(0), this.e)) {
            if (i == this.c) {
                holder.b.setVisibility(0);
                return;
            } else {
                holder.b.setVisibility(4);
                return;
            }
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
