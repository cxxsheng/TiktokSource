package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.AbstractC741320Svn;
import X.C0XNL;
import X.C1369740ldh;
import X.InterfaceC741310Svm;
import X.InterfaceC741490Sw4;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class LyricEffectItemAdapter extends AbstractC741320Svn<ViewHolder> {
    public static final /* synthetic */ int h = 0;
    public final boolean d;
    public String e;
    public InterfaceC741490Sw4 f;
    public int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<EffectModel> list = this.b;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final EffectResourceStickerView a;
        public final ImageView b;
        public ObjectAnimator c;
        public String d;
        public int e;
        public final /* synthetic */ LyricEffectItemAdapter f;

        public final void h2() {
            ObjectAnimator objectAnimator = this.c;
            if (objectAnimator != null) {
                Intrinsics.checkNotNull(objectAnimator);
                objectAnimator.cancel();
            }
            this.b.setRotation(0.0f);
            if (this.f.d) {
                this.b.setVisibility(4);
            } else {
                this.b.setImageResource(R.drawable.__res_0x7f080652);
            }
        }

        public final void i2(long j) {
            this.b.setImageResource(R.drawable.__res_0x7f080657);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, "rotation", 0.0f, 360.0f);
            this.c = objectAnimatorOfFloat;
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(800L);
            ObjectAnimator objectAnimator = this.c;
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.setRepeatMode(1);
            ObjectAnimator objectAnimator2 = this.c;
            Intrinsics.checkNotNull(objectAnimator2);
            objectAnimator2.setRepeatCount(-1);
            ObjectAnimator objectAnimator3 = this.c;
            Intrinsics.checkNotNull(objectAnimator3);
            objectAnimator3.setStartDelay(j);
            ObjectAnimator objectAnimator4 = this.c;
            Intrinsics.checkNotNull(objectAnimator4);
            objectAnimator4.start();
            ObjectAnimator objectAnimator5 = this.c;
            Intrinsics.checkNotNull(objectAnimator5);
            TimonTransmit.android_animation_Animator_addListener(objectAnimator5, new Animator.AnimatorListener() { // from class: X.0Sw7
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.b.setVisibility(4);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.b.setVisibility(4);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.b.setVisibility(0);
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final LyricEffectItemAdapter lyricEffectItemAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.f = lyricEffectItemAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mxl);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.e = 1;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(context);
            builder.setCircle(true);
            builder.setEnableText(true);
            builder.setEnableDotView(false);
            builder.setImageWidth((int) UIUtils.dip2Px(52.0f));
            builder.setImageHeight((int) UIUtils.dip2Px(52.0f));
            builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
            builder.setBorderColorRes(R.color.__res_0x7f061c03);
            builder.setTextSelectedColor(R.color.__res_0x7f061c03);
            EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
            effectResourceStickerViewBuild.LJIIZILJ(false);
            effectResourceStickerViewBuild.LJIJ(false);
            TextView textView = effectResourceStickerViewBuild.getTextView();
            if (textView != null) {
                textView.setTextSize(11.0f);
            }
            this.a = effectResourceStickerViewBuild;
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.by)).addView(effectResourceStickerViewBuild);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(effectResourceStickerViewBuild, new View.OnClickListener() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectItemAdapter.ViewHolder.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    LyricEffectItemAdapter lyricEffectItemAdapter2;
                    int i;
                    int adapterPosition = ViewHolder.this.getAdapterPosition();
                    int i2 = -1;
                    if (adapterPosition != -1 && (i = (lyricEffectItemAdapter2 = lyricEffectItemAdapter).g) != adapterPosition) {
                        if (FileUtils.LIZJ(((EffectModel) ((ArrayList) lyricEffectItemAdapter2.b).get(adapterPosition)).resDir)) {
                            i2 = adapterPosition;
                        }
                        lyricEffectItemAdapter2.g = i2;
                        InterfaceC741490Sw4.LIZ.getClass();
                        LyricEffectItemAdapter lyricEffectItemAdapter3 = lyricEffectItemAdapter;
                        InterfaceC741490Sw4 interfaceC741490Sw4 = lyricEffectItemAdapter3.f;
                        if (interfaceC741490Sw4 != null) {
                            ViewHolder viewHolder = ViewHolder.this;
                            interfaceC741490Sw4.LIZ((EffectModel) ((ArrayList) lyricEffectItemAdapter3.b).get(viewHolder.getAdapterPosition()), adapterPosition, new ALambdaS848S0100000_17(viewHolder, 1018));
                            if (lyricEffectItemAdapter3.d) {
                                viewHolder.i2(300L);
                            }
                            lyricEffectItemAdapter3.notifyItemChanged(i);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.lyr.LyricEffectItemAdapter$ViewHolder$3", "com_ss_android_ugc_gamora_editor_sticker_lyric_LyricEffectItemAdapter$ViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LLLLLIL(String str) {
        this.e = str;
        if (str == null) {
            int i = this.g;
            if (i != -1) {
                this.g = -1;
                notifyItemChanged(i);
                return;
            }
            return;
        }
        int i2 = 0;
        this.g = 0;
        int size = ((ArrayList) this.b).size();
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (Intrinsics.areEqual(((EffectModel) ((ArrayList) this.b).get(i2)).key, this.e)) {
                this.g = i2;
                break;
            }
            i2++;
        }
        notifyItemChanged(this.g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object systemService = parent.getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d1e26, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        ViewHolder holder = (ViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int iLLLLIL = LLLLIL(i);
        EffectModel effectModel = (EffectModel) ((ArrayList) holder.f.b).get(i);
        String str = effectModel.iconUrl;
        if (str != null && !Intrinsics.areEqual(str, holder.d)) {
            EffectResourceStickerView effectResourceStickerView = holder.a;
            if (effectResourceStickerView != null) {
                String iconUrl = effectModel.iconUrl;
                Intrinsics.checkNotNullExpressionValue(iconUrl, "iconUrl");
                C1369740ldh.LIZIZ(effectResourceStickerView, iconUrl, Bitmap.Config.ARGB_8888);
            }
            String iconUrl2 = effectModel.iconUrl;
            Intrinsics.checkNotNullExpressionValue(iconUrl2, "iconUrl");
            char[] charArray = iconUrl2.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            holder.d = new String(charArray);
        }
        EffectResourceStickerView effectResourceStickerView2 = holder.a;
        if (effectResourceStickerView2 != null) {
            effectResourceStickerView2.setText(effectModel.name);
        }
        EffectResourceStickerView effectResourceStickerView3 = holder.a;
        if (effectResourceStickerView3 != null) {
            if (i == holder.f.g) {
                z = true;
            } else {
                z = false;
            }
            C1369740ldh.LJI(effectResourceStickerView3, z);
        }
        EffectResourceStickerView effectResourceStickerView4 = holder.a;
        if (effectResourceStickerView4 != null) {
            effectResourceStickerView4.getImageView().l = true;
        }
        if (holder.f.d) {
            holder.b.setVisibility(4);
            return;
        }
        if (holder.e == iLLLLIL) {
            return;
        }
        holder.e = iLLLLIL;
        if (iLLLLIL != 2) {
            if (iLLLLIL != 4) {
                if (iLLLLIL != 8) {
                    if (iLLLLIL != 16) {
                        if (iLLLLIL != 32) {
                            return;
                        }
                        holder.b.setVisibility(0);
                        holder.h2();
                        return;
                    }
                    holder.h2();
                    holder.b.setVisibility(8);
                    return;
                }
                holder.i2(0L);
                return;
            }
            holder.b.setVisibility(8);
            return;
        }
        holder.h2();
        holder.b.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricEffectItemAdapter(StyleRecyclerView recyclerView, InterfaceC741310Svm interfaceC741310Svm, boolean z) {
        super(interfaceC741310Svm);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.d = z;
        this.g = -1;
    }
}
