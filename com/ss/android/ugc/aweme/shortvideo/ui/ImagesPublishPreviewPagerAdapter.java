package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0SBP;
import X.C0SDQ;
import X.C676680QZj;
import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewCloseTouchSpaceExitExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.tag.InteractTagViewGroup;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImagesPublishPreviewPagerAdapter extends PagerAdapter {
    public final Context a;
    public final List<String> b;
    public final VideoPublishEditModel c;
    public final View.OnClickListener d;
    public final Function0<Unit> e;
    public final ArrayList<C0SDQ> f;
    public final SparseArray<FrameLayout> g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<String> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final Pair<Boolean, Boolean> LJJ(int... positions) {
        boolean z;
        Intrinsics.checkNotNullParameter(positions, "positions");
        boolean z2 = true;
        boolean z3 = true;
        for (int i : positions) {
            if (i >= this.g.size() || i < 0) {
                if (i < this.f.size()) {
                    z = true;
                } else {
                    z = false;
                }
                z3 &= z;
                z2 = false;
            }
        }
        return TuplesKt.to(Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = this.g.get(i);
        if (frameLayout != null && frameLayout.getParent() == null) {
            container.addView(frameLayout);
            return frameLayout;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1d1b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setContentDescription(this.a.getString(R.string.__res_0x7f114db0));
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lg7);
        simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        ((InteractTagViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l38)).setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (i < this.f.size()) {
            if (FileUtils.LIZJ(this.f.get(i).LIZ)) {
                AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File(this.f.get(i).LIZ)).toString());
                InteractTagViewGroup interactTagViewGroup = (InteractTagViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l38);
                String str = this.f.get(i).LIZ;
                Intrinsics.checkNotNull(interactTagViewGroup);
                LJJI(str, interactTagViewGroup, i);
            }
        } else {
            simpleDraweeView.setBackgroundResource(R.color.__res_0x7f0603d9);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, this.d);
        if ((C676680QZj.LIZ() && !VideoPublishEditModelExt.LJJIJL(this.c)) || !PublishPreviewCloseTouchSpaceExitExperiment.LIZ()) {
            final ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 210);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(simpleDraweeView, new View.OnTouchListener(aLambdaS848S0100000_17) { // from class: X.08wk
                public final Function0<Unit> a;
                public float b;
                public final float c;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS848S0100000_17, "onDropDown");
                    this.a = aLambdaS848S0100000_17;
                    this.c = ViewConfiguration.get(C2268221DjV.LIZIZ()).getScaledTouchSlop();
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View v, MotionEvent event) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(event, "event");
                    event.getX();
                    float y = event.getY();
                    int action = event.getAction();
                    if (action != 0) {
                        if (action == 1 && y - this.b > this.c * 10) {
                            this.a.invoke();
                            return true;
                        }
                        return false;
                    }
                    event.getX();
                    this.b = event.getY();
                    return false;
                }
            });
        }
        this.g.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object view) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) view);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(java.lang.String r14, com.ss.android.ugc.aweme.shortvideo.tag.InteractTagViewGroup r15, int r16) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewPagerAdapter.LJJI(java.lang.String, com.ss.android.ugc.aweme.shortvideo.tag.InteractTagViewGroup, int):void");
    }

    public ImagesPublishPreviewPagerAdapter(Context context, List importlistView, VideoPublishEditModel mModel, C0SBP pagerClickListener, Function0 quit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(importlistView, "importlistView");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(pagerClickListener, "pagerClickListener");
        Intrinsics.checkNotNullParameter(quit, "quit");
        this.a = context;
        this.b = importlistView;
        this.c = mModel;
        this.d = pagerClickListener;
        this.e = quit;
        this.f = new ArrayList<>();
        this.g = new SparseArray<>();
    }
}
