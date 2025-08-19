package com.ss.android.ugc.aweme.bullet.reader;

import X.C02TU;
import X.C0O55;
import X.C0WOU;
import X.C0XNL;
import X.C2217181BjN;
import X.C2217191BjO;
import X.C2217201BjP;
import X.C2217211BjQ;
import X.C2217221BjR;
import X.C2217291BjY;
import X.C2217381Bjh;
import X.C2217391Bji;
import X.C2217411Bjk;
import X.C2217421Bjl;
import X.C2217441Bjn;
import X.C2217531Bjw;
import X.C2217571Bk0;
import X.C2217651Bk8;
import X.C2217941Bkb;
import X.C2218291BlA;
import X.C2218321BlD;
import X.C601602Gd;
import X.InterfaceC549430LZy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ASListenerS33S0100000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.SearchNativeReaderAB;
import com.ss.android.ugc.aweme.bullet.novel.FastScroller;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class NovelMenuLayout extends C0WOU {
    public static final C2218321BlD T = C2218321BlD.LIZ;
    public RecyclerView A;
    public C2217391Bji B;
    public boolean C;
    public boolean D;
    public boolean E;
    public InterfaceC549430LZy F;
    public int G;
    public int H;
    public ISchemaData I;

    /* renamed from: J, reason: collision with root package name */
    public C2217411Bjk f8780J;
    public final int K;
    public final int L;
    public boolean M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public int f8781O;
    public long P;
    public final boolean Q;
    public boolean R;
    public ObjectAnimator S;
    public int b;
    public int c;
    public int d;
    public ViewGroup e;
    public ViewGroup f;
    public ImageView g;
    public ImageView h;
    public TextView i;
    public ObjectAnimator j;
    public boolean k;
    public final ArrayList<View> l;

    /* renamed from: m, reason: collision with root package name */
    public DrawerLayout f8782m;
    public FrameLayout n;
    public TextView o;
    public TextView p;
    public TextView q;
    public ViewGroup r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f8783t;
    public ImageView u;
    public SmartImageView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public C2217191BjO z;

    public final boolean getCanLoadMore() {
        return this.C;
    }

    public final int getCurrentChapterIndex() {
        return this.H;
    }

    public final int getCurrentChapterNumber() {
        return this.G;
    }

    public final long getLoadCatalogStartTime() {
        return this.P;
    }

    public final boolean getNativeReaderEnable() {
        return this.Q;
    }

    public final int getPageTurnMode() {
        return this.d;
    }

    public final int getSelectorIndex() {
        return this.f8781O;
    }

    public final int getTheme() {
        return this.b;
    }

    private final int getMenuBackgroundColor() {
        return C2217381Bjh.LIZ(this.b);
    }

    public final boolean LIZIZ() {
        int size;
        List<C02TU> listLJFF;
        int i = this.f8781O;
        C2217211BjQ c2217211BjQLIZJ = this.z.LIZJ();
        if (c2217211BjQLIZJ != null && (listLJFF = c2217211BjQLIZJ.LJFF()) != null) {
            size = listLJFF.size();
        } else {
            size = 0;
        }
        if (i >= size) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C2217441Bjn c2217441Bjn;
        if (!this.Q) {
            return;
        }
        this.C = false;
        C2217391Bji c2217391Bji = this.B;
        if (c2217391Bji != null) {
            int itemCount = c2217391Bji.getItemCount();
            RecyclerView recyclerView = this.A;
            String string = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(itemCount);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C2217441Bjn) && (c2217441Bjn = (C2217441Bjn) viewHolderFindViewHolderForAdapterPosition) != null) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11784f);
                }
                TextView textView = c2217441Bjn.a;
                if (string == null) {
                    string = "";
                }
                textView.setText(string);
            }
        }
    }

    public final void LJFF() {
        String string;
        if (!this.Q) {
            return;
        }
        this.C = false;
        C2217391Bji c2217391Bji = this.B;
        if (c2217391Bji != null) {
            c2217391Bji.g = false;
            c2217391Bji.notifyDataSetChanged();
        }
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1u1_res_0x7f0ab510);
        Context context = textView.getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11784f);
        } else {
            string = null;
        }
        textView.setText(string);
        textView.setVisibility(0);
    }

    public final void LJIILJJIL() {
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(C2217421Bjl.LIZJ(this.b, 1));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gju).setBackgroundColor(C2217421Bjl.LIZJ(this.b, 2));
        LJIILIIL();
        C2217391Bji c2217391Bji = this.B;
        if (c2217391Bji != null) {
            c2217391Bji.c = this.b;
            c2217391Bji.notifyDataSetChanged();
        }
    }

    public final void LIZJ() {
        ObjectAnimator objectAnimator = this.S;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        int measuredHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b9__res_0x7f0a12a7).getMeasuredHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dc6).getMeasuredHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_a_res_0x7f0a12a8).getMeasuredHeight();
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            ViewGroup viewGroup2 = this.f;
            Intrinsics.checkNotNull(viewGroup2);
            measuredHeight += viewGroup2.getMeasuredHeight();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a_x_res_0x7f0a0c61), "translationY", 0.0f, measuredHeight);
        this.S = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(250L);
        ObjectAnimator objectAnimator2 = this.S;
        Intrinsics.checkNotNull(objectAnimator2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimator2, new AnimatorListenerAdapter() { // from class: X.1Bjr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ObjectAnimator objectAnimator3 = this.a.S;
                Intrinsics.checkNotNull(objectAnimator3);
                TimonTransmit.android_animation_Animator_removeListener(objectAnimator3, this);
                NovelMenuLayout novelMenuLayout = this.a;
                novelMenuLayout.S = null;
                ViewGroup viewGroup3 = novelMenuLayout.e;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                ViewGroup viewGroup4 = novelMenuLayout.f;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
                novelMenuLayout.LJIIZILJ(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ObjectAnimator objectAnimator3 = this.a.S;
                Intrinsics.checkNotNull(objectAnimator3);
                TimonTransmit.android_animation_Animator_removeListener(objectAnimator3, this);
                NovelMenuLayout novelMenuLayout = this.a;
                novelMenuLayout.S = null;
                ViewGroup viewGroup3 = novelMenuLayout.e;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                ViewGroup viewGroup4 = novelMenuLayout.f;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
                novelMenuLayout.LJIIZILJ(false);
            }
        });
        ObjectAnimator objectAnimator3 = this.S;
        Intrinsics.checkNotNull(objectAnimator3);
        objectAnimator3.start();
        this.D = false;
    }

    public final void LJI() {
        String str;
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = this.I;
        if (this.R) {
            str = "reverse_order";
        } else {
            str = "order";
        }
        c2218291BlA.getClass();
        C2218291BlA.LJIJJLI(iSchemaData, "novel_catalog", str);
        this.R = !this.R;
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, this.R));
        }
        if (this.A != null) {
            ((FastScroller) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iaa)).setReverseLayout(this.R);
        }
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 != null) {
            TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.1Bjj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    LinearLayoutManager linearLayoutManager2;
                    int itemCount;
                    NovelMenuLayout novelMenuLayout = this.a;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (novelMenuLayout.R) {
                        RecyclerView recyclerView3 = novelMenuLayout.A;
                        if (recyclerView3 != null) {
                            layoutManager = recyclerView3.getLayoutManager();
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                            C2217391Bji c2217391Bji = this.a.B;
                            if (c2217391Bji != null) {
                                itemCount = c2217391Bji.getItemCount() - 1;
                            } else {
                                itemCount = 0;
                            }
                            linearLayoutManager2.scrollToPositionWithOffset(itemCount, 0);
                            return;
                        }
                        return;
                    }
                    RecyclerView recyclerView4 = novelMenuLayout.A;
                    if (recyclerView4 != null) {
                        layoutManager = recyclerView4.getLayoutManager();
                    }
                    if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                        return;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                }
            });
        }
        LJIJJ();
    }

    public final void LJIIIIZZ() {
        RecyclerView recyclerView;
        LinearLayoutManager linearLayoutManager;
        int i;
        DrawerLayout drawerLayout = this.f8782m;
        if (drawerLayout == null) {
            return;
        }
        LJIIIZ(true);
        RecyclerView recyclerView2 = this.A;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            C2217391Bji c2217391Bji = this.B;
            int height = 0;
            if (c2217391Bji != null) {
                i = c2217391Bji.f;
            } else {
                i = 0;
            }
            RecyclerView recyclerView3 = this.A;
            if (recyclerView3 != null) {
                height = recyclerView3.getHeight();
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayoutManager.scrollToPositionWithOffset(i, (height - C0O55.LIZ(context, 54.0f)) / 2);
        }
        drawerLayout.openDrawer(8388611);
        if (this.Q && (recyclerView = this.A) != null) {
            LJIIL(recyclerView);
        }
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = this.I;
        c2218291BlA.getClass();
        C2218291BlA.LJIL(iSchemaData, "novel_catalog");
    }

    public final void LJIILL() {
        NextLiveData<Integer> nextLiveData;
        Integer value;
        int i;
        boolean z;
        C2217411Bjk c2217411Bjk = this.f8780J;
        if (c2217411Bjk != null && (nextLiveData = c2217411Bjk.b) != null && (value = nextLiveData.getValue()) != null) {
            int iIntValue = value.intValue();
            TextView textView = this.i;
            if (textView != null) {
                textView.setText(String.valueOf(iIntValue));
            }
            ImageView imageView = this.g;
            boolean z2 = true;
            if (imageView != null) {
                if (iIntValue > 17) {
                    z = true;
                } else {
                    z = false;
                }
                imageView.setEnabled(z);
            }
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                if (iIntValue >= 28) {
                    z2 = false;
                }
                imageView2.setEnabled(z2);
            }
            ImageView imageView3 = this.g;
            int i2 = 255;
            if (imageView3 != null) {
                if (imageView3.isEnabled()) {
                    i = 255;
                } else {
                    i = 53;
                }
                imageView3.getDrawable().setAlpha(i);
            }
            ImageView imageView4 = this.h;
            if (imageView4 != null) {
                if (!imageView4.isEnabled()) {
                    i2 = 53;
                }
                imageView4.getDrawable().setAlpha(i2);
            }
        }
    }

    public final void LJIJI() {
        boolean z;
        List<C2217181BjN> listLJ;
        if (this.H > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextView textView = this.p;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            TextView textView2 = this.p;
            if (textView2 != null) {
                textView2.setEnabled(true);
            }
        } else {
            TextView textView3 = this.p;
            if (textView3 != null) {
                textView3.setAlpha(0.3f);
            }
            TextView textView4 = this.p;
            if (textView4 != null) {
                textView4.setEnabled(false);
            }
        }
        int i = this.H;
        int size = -1;
        if (i != -1) {
            C2217211BjQ c2217211BjQLIZJ = this.z.LIZJ();
            if (c2217211BjQLIZJ != null && (listLJ = c2217211BjQLIZJ.LJ()) != null) {
                size = listLJ.size() - 1;
            }
            if (i < size) {
                TextView textView5 = this.q;
                if (textView5 != null) {
                    textView5.setAlpha(1.0f);
                }
                TextView textView6 = this.q;
                if (textView6 != null) {
                    textView6.setEnabled(true);
                    return;
                }
                return;
            }
        }
        TextView textView7 = this.q;
        if (textView7 != null) {
            textView7.setAlpha(0.3f);
        }
        TextView textView8 = this.q;
        if (textView8 == null) {
            return;
        }
        textView8.setEnabled(false);
    }

    public final void LJIJJ() {
        int i;
        float f;
        int iLIZJ = C2217421Bjl.LIZJ(this.b, 3);
        ImageView imageView = this.u;
        if (imageView != null) {
            if (this.R) {
                f = 0.0f;
            } else {
                f = 180.0f;
            }
            imageView.setRotation(f);
        }
        ImageView imageView2 = this.u;
        if (imageView2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i2 = this.b;
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085202);
            if (drawable != null) {
                drawable.setTint(C2217421Bjl.LIZ(1.0f, i2, 1));
            }
            imageView2.setImageDrawable(drawable);
        }
        TextView textView = this.f8783t;
        if (textView != null) {
            if (this.R) {
                i = R.string.__res_0x7f11234c;
            } else {
                i = R.string.__res_0x7f110684;
            }
            textView.setText(i);
        }
        TextView textView2 = this.f8783t;
        if (textView2 != null) {
            textView2.setTextColor(iLIZJ);
        }
    }

    public final int getTotalChapter() {
        List<C2217181BjN> listLJ;
        List<C2217181BjN> listLJ2;
        List<C02TU> listLJFF;
        C02TU c02tu;
        Integer numLIZ;
        if (Intrinsics.areEqual(C2217291BjY.LIZ(this.z), "first_selector")) {
            C2217211BjQ c2217211BjQLIZJ = this.z.LIZJ();
            if (c2217211BjQLIZJ != null && (listLJFF = c2217211BjQLIZJ.LJFF()) != null && (c02tu = (C02TU) CollectionsKt___CollectionsKt.last((List) listLJFF)) != null && (numLIZ = c02tu.LIZ()) != null) {
                return numLIZ.intValue();
            }
            C2217211BjQ c2217211BjQLIZJ2 = this.z.LIZJ();
            if (c2217211BjQLIZJ2 != null && (listLJ2 = c2217211BjQLIZJ2.LJ()) != null) {
                return listLJ2.size();
            }
            return 0;
        }
        C2217211BjQ c2217211BjQLIZJ3 = this.z.LIZJ();
        if (c2217211BjQLIZJ3 != null && (listLJ = c2217211BjQLIZJ3.LJ()) != null) {
            return listLJ.size();
        }
        return 0;
    }

    public final void LJIILIIL() {
        String strLIZJ;
        String strLIZ;
        String strLIZ2;
        C2217221BjR c2217221BjRLIZIZ;
        String strLJIIIIZZ;
        int iLIZJ = C2217421Bjl.LIZJ(this.b, 3);
        TextView textView = this.s;
        if (textView != null) {
            textView.setTextColor(iLIZJ);
        }
        TextView textView2 = this.w;
        if (textView2 != null) {
            textView2.setTextColor(C2217421Bjl.LIZ(0.4f, this.b, 1));
        }
        LJIJJ();
        C2217211BjQ c2217211BjQLIZJ = this.z.LIZJ();
        String str = "";
        if (c2217211BjQLIZJ == null || (strLIZJ = c2217211BjQLIZJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        C2217211BjQ c2217211BjQLIZJ2 = this.z.LIZJ();
        if (c2217211BjQLIZJ2 == null || (strLIZ = c2217211BjQLIZJ2.LIZ()) == null) {
            strLIZ = "";
        }
        C2217211BjQ c2217211BjQLIZJ3 = this.z.LIZJ();
        if (c2217211BjQLIZJ3 != null && (strLJIIIIZZ = c2217211BjQLIZJ3.LJIIIIZZ()) != null) {
            str = strLJIIIIZZ;
        }
        TextView textView3 = this.s;
        if (textView3 != null) {
            textView3.setTextColor(iLIZJ);
        }
        TextView textView4 = this.s;
        if (textView4 != null) {
            textView4.setText(strLIZJ);
        }
        if (TextUtils.isEmpty(str)) {
            SmartImageView smartImageView = this.v;
            if (smartImageView != null) {
                smartImageView.setActualImageResource(R.drawable.__res_0x7f080e58);
            }
        } else {
            SmartImageView smartImageView2 = this.v;
            if (smartImageView2 != null) {
                smartImageView2.setImageURI(str);
            }
        }
        TextView textView5 = this.w;
        if (textView5 != null) {
            textView5.setText(strLIZ);
        }
        TextView textView6 = this.x;
        if (textView6 != null) {
            C2217211BjQ c2217211BjQLIZJ4 = this.z.LIZJ();
            if (c2217211BjQLIZJ4 == null || (c2217221BjRLIZIZ = c2217211BjQLIZJ4.LIZIZ()) == null || (strLIZ2 = c2217221BjRLIZIZ.LIZ()) == null) {
                strLIZ2 = "章节目录";
            }
            textView6.setText(strLIZ2);
        }
        int totalChapter = getTotalChapter();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 20849);
        sb.append(totalChapter);
        sb.append((char) 31456);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView7 = this.y;
        if (textView7 != null) {
            textView7.setText(strRelease);
        }
        TextView textView8 = this.x;
        if (textView8 != null) {
            textView8.setTextColor(iLIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ() {
        /*
            r11 = this;
            boolean r0 = r11.Q
            if (r0 != 0) goto L5
            return
        L5:
            android.view.ViewGroup r0 = r11.f
            if (r0 != 0) goto La
            return
        La:
            com.dragon.reader.lib.ReaderClient r0 = r11.readerClient
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.dragon.reader.lib.interfaces.IReaderConfig r0 = r0.getReaderConfig()
            int r5 = r0.getOriginalPageTurnMode()
            r1 = 2131393783(0x7f0a7cf7, float:1.8408232E38)
            r2 = 2131393782(0x7f0a7cf6, float:1.840823E38)
            r3 = 2131393781(0x7f0a7cf5, float:1.8408228E38)
            r4 = 2131393780(0x7f0a7cf4, float:1.8408226E38)
            r9 = 1
            if (r5 == r9) goto Le6
            r0 = 2
            if (r5 == r0) goto Le1
            r0 = 3
            if (r5 == r0) goto Ldc
            r0 = 4
            if (r5 != r0) goto Le6
            r8 = 2131393783(0x7f0a7cf7, float:1.8408232E38)
        L32:
            com.dragon.reader.lib.ReaderClient r0 = r11.readerClient
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.dragon.reader.lib.interfaces.IReaderConfig r0 = r0.getReaderConfig()
            boolean r10 = r0.isAutoPageMode()
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 5
            r7.<init>(r0)
            android.view.ViewGroup r0 = r11.f
            if (r0 == 0) goto L52
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            if (r0 == 0) goto L52
            r7.add(r0)
        L52:
            android.view.ViewGroup r0 = r11.f
            if (r0 == 0) goto L5f
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r3)
            if (r0 == 0) goto L5f
            r7.add(r0)
        L5f:
            android.view.ViewGroup r0 = r11.f
            if (r0 == 0) goto L6c
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            if (r0 == 0) goto L6c
            r7.add(r0)
        L6c:
            android.view.ViewGroup r0 = r11.f
            if (r0 == 0) goto L79
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            if (r0 == 0) goto L79
            r7.add(r0)
        L79:
            int r6 = r7.size()
            r5 = 0
        L7e:
            if (r5 >= r6) goto Leb
            java.lang.Object r4 = r7.get(r5)
            android.view.View r4 = (android.view.View) r4
            int r0 = r4.getId()
            if (r0 != r8) goto Lda
            r0 = 1
        L8d:
            r4.setSelected(r0)
            r0 = r10 ^ 1
            r4.setEnabled(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r10 == 0) goto Ld7
            r0 = 1056964608(0x3f000000, float:0.5)
        L9b:
            r4.setAlpha(r0)
            boolean r0 = r11.Q
            if (r0 == 0) goto Lc5
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            android.graphics.drawable.Drawable r3 = r0.mutate()
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            android.graphics.drawable.GradientDrawable r3 = (android.graphics.drawable.GradientDrawable) r3
            boolean r0 = r4.isSelected()
            if (r0 == 0) goto Lc8
            int r1 = r11.L
            int r0 = r11.b
            int r0 = X.C2217421Bjl.LIZ(r2, r0, r9)
            r3.setStroke(r1, r0)
        Lc2:
            androidx.core.view.ViewCompat.setBackground(r4, r3)
        Lc5:
            int r5 = r5 + 1
            goto L7e
        Lc8:
            int r2 = r11.K
            int r1 = r11.b
            r0 = 1036831949(0x3dcccccd, float:0.1)
            int r0 = X.C2217421Bjl.LIZ(r0, r1, r9)
            r3.setStroke(r2, r0)
            goto Lc2
        Ld7:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L9b
        Lda:
            r0 = 0
            goto L8d
        Ldc:
            r8 = 2131393782(0x7f0a7cf6, float:1.840823E38)
            goto L32
        Le1:
            r8 = 2131393781(0x7f0a7cf5, float:1.8408228E38)
            goto L32
        Le6:
            r8 = 2131393780(0x7f0a7cf4, float:1.8408226E38)
            goto L32
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout.LJIJ():void");
    }

    public final void LJIL() {
        ImageView imageView;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            return;
        }
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.setBackgroundColor(getMenuBackgroundColor());
        ViewGroup viewGroup2 = this.f;
        int i = 0;
        if (viewGroup2 != null) {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0gp_res_0x7f0aac72);
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0gq_res_0x7f0aac73);
            ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0f4_res_0x7f0aac59);
            ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0ft_res_0x7f0aac4e);
            ImageView imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0fs_res_0x7f0aac4d);
            imageView2.getBackground().setTintList(C2217531Bjw.LIZIZ(1));
            imageView3.getBackground().setTintList(C2217531Bjw.LIZIZ(2));
            imageView4.getBackground().setTintList(C2217531Bjw.LIZIZ(3));
            imageView5.getBackground().setTintList(C2217531Bjw.LIZIZ(4));
            imageView6.getBackground().setTintList(C2217531Bjw.LIZIZ(5));
            if (this.b == 1) {
                z = true;
            } else {
                z = false;
            }
            imageView2.setSelected(z);
            if (this.b == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            imageView3.setSelected(z2);
            if (this.b == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageView4.setSelected(z3);
            if (this.b == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            imageView5.setSelected(z4);
            if (this.b == 5) {
                z5 = true;
            } else {
                z5 = false;
            }
            imageView6.setSelected(z5);
        }
        ImageView imageView7 = this.g;
        if (imageView7 != null && (imageView = this.h) != null) {
            ImageView[] imageViewArr = {imageView7, imageView};
            do {
                ImageView imageView8 = imageViewArr[i];
                imageView8.setImageDrawable(C2217531Bjw.LIZ(this.b, imageView8.getDrawable()));
                i++;
            } while (i < 2);
            imageView7.getBackground().setTint(C2217421Bjl.LIZ(1.0f, this.b, 1));
            imageView.getBackground().setTint(C2217421Bjl.LIZ(1.0f, this.b, 1));
        }
        if (this.Q) {
            LJIJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout.LJIILLIIL():void");
    }

    public final void setCanLoadMore(boolean z) {
        this.C = z;
    }

    public final void setCurrentChapterIndex(int i) {
        this.H = i;
    }

    public final void setCurrentChapterNumber(int i) {
        this.G = i;
    }

    public final void setFirstShowing(boolean z) {
        this.E = z;
    }

    public final void setLoadCatalogStartTime(long j) {
        this.P = j;
    }

    public final void setPageTurnMode(int i) {
        this.d = i;
    }

    public final void setSchemaData(ISchemaData iSchemaData) {
        this.I = iSchemaData;
    }

    public final void setSelectorIndex(int i) {
        this.f8781O = i;
    }

    public final void setShowing(boolean z) {
        this.D = z;
    }

    public final void setTheme(int i) {
        this.b = i;
    }

    public final void setOnChapterClickListener(InterfaceC549430LZy onMenuClickListener) {
        Intrinsics.checkNotNullParameter(onMenuClickListener, "onMenuClickListener");
        this.F = onMenuClickListener;
    }

    public final void LIZ(View view) {
        if (view != null && !this.l.contains(view)) {
            this.l.add(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04fn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1198804fn.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1198804fn viewOnClickListenerC1198804fn, View view2) {
                    String simpleName;
                    viewOnClickListenerC1198804fn.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1198804fn.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.NovelMenuLayout$addToInterceptActionDownViewList$1", "com_ss_android_ugc_aweme_bullet_reader_NovelMenuLayout$addToInterceptActionDownViewList$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJII(int i) {
        NextLiveData<Integer> nextLiveData;
        if (i == this.b) {
            return;
        }
        this.b = i;
        C2217411Bjk c2217411Bjk = this.f8780J;
        if (c2217411Bjk != null && (nextLiveData = c2217411Bjk.a) != null) {
            nextLiveData.setValue(Integer.valueOf(i));
        }
    }

    public final void LJIIL(RecyclerView recyclerView) {
        if (!this.Q) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() == r2.getItemCount() - 1) {
            LIZLLL(new C2217651Bk8() { // from class: com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout$tryToLoadMore$1
                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                public final void LIZ(FragmentActivity fragmentActivity) {
                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                    ISchemaData iSchemaData = this.LIZ.I;
                    String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZ.getLoadCatalogStartTime());
                    c2218291BlA.getClass();
                    C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", "2");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS878S0100000_47(this.LIZ, 177));
                }

                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                public final void LIZIZ(FragmentActivity fragmentActivity) {
                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                    ISchemaData iSchemaData = this.LIZ.I;
                    String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZ.getLoadCatalogStartTime());
                    c2218291BlA.getClass();
                    C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", "3");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS878S0100000_47(this.LIZ, 176));
                }

                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                public final void LIZLLL(int i) {
                    if (i == 2001) {
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        ISchemaData iSchemaData = this.LIZ.I;
                        String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZ.getLoadCatalogStartTime());
                        c2218291BlA.getClass();
                        C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", "5");
                    }
                }
            });
        }
    }

    public final void LJIIZILJ(boolean z) {
        int i;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_b_res_0x7f0a12a9);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i2 = this.b;
        if (z) {
            i = R.drawable.__res_0x7f082a65;
        } else {
            i = R.drawable.__res_0x7f082a64;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null) {
            drawable.setTint(C2217421Bjl.LIZ(0.9f, i2, 1));
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }

    @Override // X.C0WOU, com.dragon.reader.lib.drawlevel.view.AbsReaderLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.NovelMenuLayout", "com_ss_android_ugc_aweme_bullet_reader_NovelMenuLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(boolean z) {
        if (this.Q) {
            if (z) {
                DrawerLayout drawerLayout = this.f8782m;
                if (drawerLayout != null) {
                    drawerLayout.setDrawerLockMode(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gju).setVisibility(0);
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    return;
                }
                return;
            }
            DrawerLayout drawerLayout2 = this.f8782m;
            if (drawerLayout2 != null) {
                drawerLayout2.setDrawerLockMode(1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gju).setVisibility(4);
            FrameLayout frameLayout2 = this.n;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(4);
            return;
        }
        if (z) {
            DrawerLayout drawerLayout3 = this.f8782m;
            if (drawerLayout3 != null) {
                drawerLayout3.setDrawerLockMode(0);
            }
            DrawerLayout drawerLayout4 = this.f8782m;
            if (drawerLayout4 != null) {
                drawerLayout4.setClickable(true);
            }
            DrawerLayout drawerLayout5 = this.f8782m;
            if (drawerLayout5 == null) {
                return;
            }
            drawerLayout5.setVisibility(0);
            return;
        }
        DrawerLayout drawerLayout6 = this.f8782m;
        if (drawerLayout6 != null) {
            drawerLayout6.setDrawerLockMode(1);
        }
        DrawerLayout drawerLayout7 = this.f8782m;
        if (drawerLayout7 != null) {
            drawerLayout7.setClickable(false);
        }
        DrawerLayout drawerLayout8 = this.f8782m;
        if (drawerLayout8 == null) {
            return;
        }
        drawerLayout8.setVisibility(4);
    }

    @Override // X.C0WOU, com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void onPageTurnModeChanged(boolean z) {
        if (!this.Q) {
            return;
        }
        this.readerClient.getFrameController().getCurrentView().setBackgroundColor(this.readerClient.getReaderConfig().getBackgroundColor());
        this.readerClient.getFrameController().getPreviousView().setBackgroundColor(this.readerClient.getReaderConfig().getBackgroundColor());
        this.readerClient.getFrameController().getNextView().setBackgroundColor(this.readerClient.getReaderConfig().getBackgroundColor());
    }

    public final void LIZLLL(C2217651Bk8 c2217651Bk8) {
        Integer numValueOf;
        int size;
        List<C02TU> listLJFF;
        C02TU c02tu;
        String strLIZIZ;
        String strLJIIL;
        List<C02TU> listLJFF2;
        List<C02TU> listLJFF3;
        C2218321BlD c2218321BlD = T;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelMenuLayout.kt NovelMenuLayout loadMoreData type=");
        sb.append(C2217291BjY.LIZ(this.z));
        sb.append(" selectorSize=");
        C2217211BjQ c2217211BjQLIZJ = this.z.LIZJ();
        FragmentActivity fragmentActivity = null;
        if (c2217211BjQLIZJ != null && (listLJFF3 = c2217211BjQLIZJ.LJFF()) != null) {
            numValueOf = Integer.valueOf(listLJFF3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" selectorIndex=");
        sb.append(this.f8781O);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        if (this.Q && this.C && !this.M && Intrinsics.areEqual(C2217291BjY.LIZ(this.z), "first_selector")) {
            int i = this.f8781O + 1;
            C2217211BjQ c2217211BjQLIZJ2 = this.z.LIZJ();
            if (c2217211BjQLIZJ2 != null && (listLJFF2 = c2217211BjQLIZJ2.LJFF()) != null) {
                size = listLJFF2.size();
            } else {
                size = 0;
            }
            if (i >= size) {
                C2217391Bji c2217391Bji = this.B;
                if (c2217391Bji != null) {
                    c2217391Bji.g = false;
                    c2217391Bji.notifyDataSetChanged();
                    return;
                }
                return;
            }
            this.P = System.currentTimeMillis();
            this.f8781O++;
            this.M = true;
            C2217211BjQ c2217211BjQLIZJ3 = this.z.LIZJ();
            if (c2217211BjQLIZJ3 != null && (listLJFF = c2217211BjQLIZJ3.LJFF()) != null && (c02tu = listLJFF.get(this.f8781O)) != null && (strLIZIZ = c02tu.LIZIZ()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NovelMenuLayout.kt NovelMenuLayout loadMoreData: check pass url=");
                sb2.append(strLIZIZ);
                C2218321BlD.LIZ(StringBuilderCache.release(sb2), null);
                C2217941Bkb c2217941Bkb = new C2217941Bkb();
                C2217211BjQ c2217211BjQLIZJ4 = this.z.LIZJ();
                if (c2217211BjQLIZJ4 != null) {
                    strLJIIL = c2217211BjQLIZJ4.LJIIL();
                } else {
                    strLJIIL = null;
                }
                String strLIZIZ2 = C601602Gd.LIZIZ(strLIZIZ, strLJIIL);
                Context context = getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                }
                c2217941Bkb.LIZIZ(strLIZIZ2, fragmentActivity, "6", c2217651Bk8);
                return;
            }
            this.M = false;
        }
    }

    public final void LJIJJLI(Integer num) {
        boolean z;
        int menuBackgroundColor;
        int i;
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            if (this.b == 5) {
                Window window = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                C0O55.LIZIZ(window, ViewCompat.MEASURED_STATE_MASK);
            } else {
                Window window2 = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
                C0O55.LIZIZ(window2, -1);
            }
            Window window3 = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window3, "getWindow(...)");
            if (this.b != 5) {
                z = true;
            } else {
                z = false;
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if (z) {
                    i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
                } else {
                    i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
            }
            Window window4 = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window4, "getWindow(...)");
            if (num != null) {
                menuBackgroundColor = num.intValue();
            } else {
                menuBackgroundColor = getMenuBackgroundColor();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window4, 67108864);
            window4.setStatusBarColor(Color.argb(255, Color.red(menuBackgroundColor), Color.green(menuBackgroundColor), Color.blue(menuBackgroundColor)));
        }
    }

    public final void LJIIJ(C2217191BjO novelData, String webViewType) {
        int i;
        Intrinsics.checkNotNullParameter(novelData, "novelData");
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        T.getClass();
        C2218321BlD.LIZ("NovelMenuLayout.kt NovelMenuLayout setNovelCatalogData", webViewType);
        this.z = novelData;
        if (this.Q) {
            this.N = C2217291BjY.LIZ(novelData);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NovelMenuLayout.kt NovelMenuLayout setNovelCatalogData: type=");
            sb.append(this.N);
            C2218321BlD.LIZ(StringBuilderCache.release(sb), webViewType);
            if (Intrinsics.areEqual(this.N, "first_selector")) {
                if (Intrinsics.areEqual(webViewType, "5")) {
                    i = 0;
                } else {
                    i = -1;
                }
                this.f8781O = i;
                ImageView imageView = this.u;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                TextView textView = this.f8783t;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        }
        LJIILIIL();
        C2217391Bji c2217391Bji = new C2217391Bji(novelData, new ALambdaS931S0100000_47(this, 69));
        this.B = c2217391Bji;
        c2217391Bji.c = this.b;
        c2217391Bji.notifyDataSetChanged();
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.B);
        }
    }

    public final void LJIIJJI(C2217191BjO contentData, String str) {
        int iIntValue;
        String strLJIIJJI;
        List<C2217181BjN> listLJ;
        String strLJIIL;
        Integer numLJI;
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        T.getClass();
        C2218321BlD.LIZ("NovelMenuLayout.kt NovelMenuLayout setNovelContentData", str);
        C2217211BjQ c2217211BjQLIZJ = contentData.LIZJ();
        if (c2217211BjQLIZJ != null && (numLJI = c2217211BjQLIZJ.LJI()) != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -1;
        }
        this.G = iIntValue;
        C2217211BjQ c2217211BjQLIZJ2 = contentData.LIZJ();
        if (c2217211BjQLIZJ2 == null || (strLJIIJJI = c2217211BjQLIZJ2.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        C2217211BjQ c2217211BjQLIZJ3 = this.z.LIZJ();
        Object obj = null;
        if (c2217211BjQLIZJ3 != null) {
            listLJ = c2217211BjQLIZJ3.LJ();
        } else {
            listLJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelMenuLayout.kt NovelMenuLayout setNovelContentData: currentChapterNum=");
        sb.append(this.G);
        sb.append(" currentChapter=");
        sb.append(strLJIIJJI);
        C2218321BlD.LIZ(StringBuilderCache.release(sb), str);
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C2217181BjN c2217181BjN = (C2217181BjN) next;
                int i = this.G;
                Integer numLIZIZ = c2217181BjN.LIZIZ();
                if (numLIZIZ != null && i == numLIZIZ.intValue()) {
                    C2217211BjQ c2217211BjQLIZJ4 = contentData.LIZJ();
                    if (c2217211BjQLIZJ4 != null) {
                        strLJIIL = c2217211BjQLIZJ4.LJIIL();
                    } else {
                        strLJIIL = null;
                    }
                    if (C2217291BjY.LIZIZ(strLJIIL, c2217181BjN.LIZJ())) {
                        obj = next;
                        break;
                    }
                }
            }
            this.H = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) listLJ, obj);
        }
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(strLJIIJJI);
        }
        C2217391Bji c2217391Bji = this.B;
        if (c2217391Bji != null) {
            c2217391Bji.LLLLIL(this.G, strLJIIJJI);
        }
        LJIJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelMenuLayout(Context context, AttributeSet attributeSet) {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        SmartImageView smartImageView;
        TextView textView3;
        RecyclerView recyclerView;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FragmentActivity fragmentActivity;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C2217381Bjh.LIZ(this.b);
        ArrayList<View> arrayList = new ArrayList<>();
        this.l = arrayList;
        C2217411Bjk c2217411Bjk = null;
        this.z = new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
        new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
        this.C = true;
        this.E = true;
        this.G = -1;
        this.H = -1;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.K = C0O55.LIZ(context2, 1.0f);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.L = C0O55.LIZ(context3, 1.5f);
        this.N = "unknown";
        this.f8781O = -1;
        boolean zLIZ = SearchNativeReaderAB.LIZ();
        this.Q = zLIZ;
        this.b = C2217291BjY.LIZJ().getInt("theme", 1);
        int i = C2217291BjY.LIZJ().getInt("page_turn_mode", 4);
        this.d = i;
        if (this.b == 0) {
            this.b = 1;
        }
        if (i == 0) {
            this.d = 1;
        }
        int i2 = this.b;
        this.c = i2 == 5 ? 1 : i2;
        Context context4 = getContext();
        if ((context4 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context4) != null) {
            c2217411Bjk = (C2217411Bjk) ViewModelProviders.of(fragmentActivity).get(C2217411Bjk.class);
        }
        this.f8780J = c2217411Bjk;
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pt1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b9_), new ACListenerS50S0100000_13(this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_b_res_0x7f0a12a9), new ACListenerS50S0100000_13(this, 42));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b9__res_0x7f0a12a6), new ACListenerS50S0100000_13(this, 43));
        if (zLIZ && (viewGroup = this.e) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dc6)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fgf);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ul5);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_t_res_0x7f0a786c);
        TextView textView4 = this.o;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        LJIJI();
        TextView textView5 = this.p;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS50S0100000_13(this, 44));
        }
        TextView textView6 = this.q;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS50S0100000_13(this, 45));
        }
        LJIILLIIL();
        arrayList.clear();
        LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b9__res_0x7f0a12a7));
        LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dc6));
        this.f8782m = (DrawerLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.shr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6_).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1u1_res_0x7f0ab510);
        if (zLIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04fp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1199004fp.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1199004fp viewOnClickListenerC1199004fp, View view) {
                    String simpleName;
                    viewOnClickListenerC1199004fp.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1199004fp.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.NovelMenuLayout$initDrawerContent$1$1", "com_ss_android_ugc_aweme_bullet_reader_NovelMenuLayout$initDrawerContent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cor);
        this.A = recyclerView2;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, this.R));
        }
        RecyclerView recyclerView3 = this.A;
        if (recyclerView3 != null) {
            FastScroller fastScroller = (FastScroller) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iaa);
            fastScroller.getClass();
            fastScroller.a = recyclerView3;
            RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                fastScroller.g = ((LinearLayoutManager) layoutManager).getReverseLayout();
            }
            recyclerView3.addOnScrollListener(new ASListenerS33S0100000_47(fastScroller, 0));
        }
        if (zLIZ && (recyclerView = this.A) != null) {
            recyclerView.addOnScrollListener(new ASListenerS33S0100000_47(this, 1));
        }
        LJIIIZ(false);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zub);
        this.r = viewGroup2;
        if (viewGroup2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.a47);
        } else {
            textView = null;
        }
        this.s = textView;
        ViewGroup viewGroup3 = this.r;
        if (viewGroup3 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.cxj);
        } else {
            textView2 = null;
        }
        this.f8783t = textView2;
        ViewGroup viewGroup4 = this.r;
        if (viewGroup4 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.t_o);
        } else {
            imageView = null;
        }
        this.u = imageView;
        ViewGroup viewGroup5 = this.r;
        if (viewGroup5 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.shq);
        } else {
            smartImageView = null;
        }
        this.v = smartImageView;
        ViewGroup viewGroup6 = this.r;
        if (viewGroup6 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id._w_res_0x7f0a0691);
        } else {
            textView3 = null;
        }
        this.w = textView3;
        ViewGroup viewGroup7 = this.r;
        this.x = viewGroup7 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.b27) : null;
        ViewGroup viewGroup8 = this.r;
        this.y = viewGroup8 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.b26) : null;
        TextView textView7 = this.s;
        if (textView7 != null) {
            Integer[][] numArr = C2217571Bk0.LIZ;
            textView7.getPaint().setFakeBoldText(true);
            textView7.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextView textView8 = this.f8783t;
        if (textView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS40S0100000_2(this, 1506));
        }
        ImageView imageView2 = this.u;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 1507));
        }
        LJIILJJIL();
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gj7);
        DrawerLayout drawerLayout = this.f8782m;
        if (drawerLayout != null) {
            drawerLayout.addDrawerListener(new DrawerLayout.SimpleDrawerListener() { // from class: X.04T4
                @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerClosed(View drawerView) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    super.onDrawerClosed(drawerView);
                    this.LIZ.LJIIIZ(false);
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerOpened(View drawerView) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    super.onDrawerOpened(drawerView);
                    this.LIZ.LJIIIZ(true);
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerSlide(View drawerView, float f) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    super.onDrawerSlide(drawerView, f);
                    FrameLayout frameLayout = this.LIZ.n;
                    if (frameLayout != null) {
                        frameLayout.setAlpha(f);
                    }
                    if (f <= 0.0f) {
                        this.LIZ.LJIIIZ(false);
                    } else {
                        if (f < 1.0f) {
                            return;
                        }
                        this.LIZ.LJIIIZ(true);
                    }
                }
            });
        }
    }
}
