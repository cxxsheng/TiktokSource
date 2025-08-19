package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.AbstractC425780Gg1;
import X.C0GFS;
import X.C0GIT;
import X.C1G59;
import X.C2313071FZe;
import X.C425730Gfw;
import X.C425930GgG;
import X.C425940GgH;
import X.C701690RXo;
import X.C739390Ssg;
import X.C750150TNy;
import X.InterfaceC415940GCn;
import X.InterfaceC426000GgN;
import Y.ACListenerS22S0200000_9;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.property.DraftBoxSupportsAIAndTemplateReshoot;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.live.LiveModel;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class AwemeDraftPreviewHolder extends AbstractC425780Gg1<AwemeDraft> implements WeakHandler.IHandler, InterfaceC426000GgN, ByteXGenericLifecycleObserver {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public Disposable D;
    public final ACListenerS22S0200000_9 E;
    public final ACListenerS22S0200000_9 F;
    public final Map<ImageView, CloseableReference<CloseableImage>> b;
    public final boolean c;
    public final boolean d;
    public final InterfaceC415940GCn<BriefAwemeDraft> e;
    public boolean f;
    public SimpleDraweeView g;
    public FrameLayout h;
    public CheckBox i;
    public LinearLayout j;
    public TextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View f13099m;
    public ImageView n;
    public DmtTextView o;
    public DuxTextView p;
    public ConstraintLayout q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f13100t;
    public DmtTextView u;
    public LinearLayout v;
    public LongPressLayout w;
    public TextView x;
    public final C425730Gfw y;
    public final Lazy z;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void h2() {
        CoroutineScope coroutineScope;
        FrameLayout frameLayout;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C0GIT coverOverlayManager;
        Lifecycle lifecycle;
        String strLJJIJIIJI;
        SimpleDraweeView simpleDraweeView = this.g;
        if (simpleDraweeView != null) {
            AwemeDraft awemeDraft = (AwemeDraft) this.a;
            if (awemeDraft != null) {
                strLJJIJIIJI = awemeDraft.LJJIJIIJI();
            } else {
                strLJJIJIIJI = null;
            }
            simpleDraweeView.setTag(strLJJIJIIJI);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null || (coroutineScope = LifecycleKt.getCoroutineScope(lifecycle)) == null) {
            coroutineScope = GlobalScope.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AwemeDraftPreviewHolder$bindVideoThumbnail$1(this, jCurrentTimeMillis, null), 2, null);
        if (AIGCRetryConfig.LIZ() && (frameLayout = this.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (coverOverlayManager = iAICreationQueueServiceAiCreationQueueService.getCoverOverlayManager()) != null) {
                BriefAwemeDraft mData = this.a;
                Intrinsics.checkNotNullExpressionValue(mData, "mData");
                coverOverlayManager.LIZIZ(frameLayout, (AwemeDraft) mData);
            }
        }
    }

    public final Pair<AVMusic, Integer> j2() {
        AwemeDraft awemeDraft = (AwemeDraft) this.a;
        int iLJJZZIII = 0;
        AVMusic aVMusicM967clone = null;
        if (awemeDraft == null) {
            return new Pair<>(null, 0);
        }
        if (awemeDraft.LLJJIII()) {
            return new Pair<>(null, 0);
        }
        AVMusic aVMusicLJJZ = awemeDraft.LJJZ();
        if (aVMusicLJJZ != null && (aVMusicM967clone = aVMusicLJJZ.m967clone()) != null) {
            aVMusicM967clone.setMusicPriority(99);
            aVMusicM967clone.musicType = 1;
            C701690RXo.LJ().LJI(aVMusicM967clone, false);
            C0GFS c0gfs = C0GFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toVideoRecord() called with: path = [");
            sb.append(aVMusicM967clone.getPath());
            sb.append("], context = [], musicModel = [");
            sb.append(aVMusicM967clone);
            sb.append("], start = [");
            sb.append(awemeDraft.LJJZZIII());
            sb.append(']');
            C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
            iLJJZZIII = awemeDraft.LJJZZIII();
        }
        return new Pair<>(aVMusicM967clone, Integer.valueOf(iLJJZZIII));
    }

    public final void m2() {
        if (DraftBoxSupportsAIAndTemplateReshoot.LIZIZ()) {
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this.F);
            }
        } else {
            LinearLayout linearLayout2 = this.j;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this.E);
            }
        }
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 != null) {
            ViewExKt.LIZIZ(((Number) this.B.getValue()).intValue(), linearLayout3);
        }
        LinearLayout linearLayout4 = this.j;
        if (linearLayout4 != null) {
            linearLayout4.setBackground(AppCompatResources.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f08058a));
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(-1);
            textView.setText(this.itemView.getContext().getText(R.string.__res_0x7f117340));
        }
    }

    public final void i2() {
        BriefAwemeDraft mData = this.a;
        AwemeDraft awemeDraft = (AwemeDraft) mData;
        if (awemeDraft != null) {
            if (this.f) {
                Intrinsics.checkNotNullExpressionValue(mData, "mData");
                if (C2313071FZe.LIZLLL(awemeDraft)) {
                    return;
                }
                CheckBox checkBox = this.i;
                if (checkBox != null) {
                    checkBox.setChecked(!awemeDraft.LJFF());
                }
                this.e.qp(getAdapterPosition(), awemeDraft, !awemeDraft.LJFF());
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.r < 1000) {
                return;
            }
            this.r = jCurrentTimeMillis;
            LiveModel liveModelLJJLIIIJLLLLLLLZ = awemeDraft.LJJLIIIJLLLLLLLZ();
            if (liveModelLJJLIIIJLLLLLLLZ != null && Intrinsics.areEqual(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, liveModelLJJLIIIJLLLLLLLZ.getLiveType())) {
                new C425940GgH(new C425930GgG(liveModelLJJLIIIJLLLLLLLZ.getTrackExtras()).LIZ).LIZIZ("draft_video_click").LIZ();
            }
            EditorMobHelper.LIZJ(awemeDraft.LJJIII(), awemeDraft.LJLZ(), awemeDraft.LJJI(), "draft_reedit");
            this.e.px(getAdapterPosition() - 1, awemeDraft);
            return;
        }
        CreativeStyleToastFactory.LIZJ(this.itemView.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f11201b));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2() {
        /*
            Method dump skipped, instructions count: 1526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder.o2():void");
    }

    @Override // X.InterfaceC426000GgN
    public final void LLIIII(long j) {
        this.s = j;
    }

    @Override // X.InterfaceC426000GgN
    public final void t(boolean z) {
        this.f = z;
    }

    public final void k2(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC426000GgN
    public final void G0(boolean z) {
        CheckBox checkBox = this.i;
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
        o2();
    }

    public final void p2(View view) {
        if (view != null && view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public final boolean l2(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str) || TextUtils.equals(str, "0")) {
            return false;
        }
        return true;
    }

    public final void q2(boolean z) {
        Boolean boolValueOf;
        C750150TNy c750150TNyLJJJJI;
        AwemeDraft awemeDraft = (AwemeDraft) this.a;
        if (awemeDraft != null && (c750150TNyLJJJJI = awemeDraft.LJJJJI()) != null) {
            boolValueOf = Boolean.valueOf(c750150TNyLJJJJI.LJJLI());
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            if (z) {
                DmtTextView dmtTextView = this.f13100t;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView2 = this.f13100t;
            if (dmtTextView2 == null) {
                return;
            }
            dmtTextView2.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView3 = this.f13100t;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AwemeDraftPreviewHolder(android.view.View r7, java.util.Map<android.widget.ImageView, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r8, boolean r9, boolean r10, X.InterfaceC415940GCn<? extends com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft> r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder.<init>(android.view.View, java.util.Map, boolean, boolean, X.0GCn):void");
    }
}
