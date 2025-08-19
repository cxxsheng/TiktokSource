package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.AbstractC425780Gg1;
import X.C0GFS;
import X.C0JX3;
import X.C1G59;
import X.C425730Gfw;
import X.C425890GgC;
import X.C426060GgT;
import X.C701690RXo;
import X.InterfaceC415940GCn;
import X.InterfaceC426000GgN;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.property.DraftBoxSupportsAIAndTemplateReshoot;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.CoverLoadType;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class BriefDraftPreviewHolder extends AbstractC425780Gg1<BriefAwemeDraft> implements WeakHandler.IHandler, InterfaceC426000GgN, ByteXGenericLifecycleObserver {
    public final Lazy A;
    public final Lazy B;
    public String C;
    public final BriefDraftPreviewHolder$reShootLLClickListener$1 D;
    public final BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1 E;
    public C425890GgC F;
    public AwemeDraft G;
    public final Map<ImageView, CloseableReference<CloseableImage>> b;
    public final boolean c;
    public final boolean d;
    public final InterfaceC415940GCn<BriefAwemeDraft> e;
    public boolean f;
    public SimpleDraweeView g;
    public CheckBox h;
    public LinearLayout i;
    public TextView j;
    public ImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f13101m;
    public DmtTextView n;
    public DuxTextView o;
    public ConstraintLayout p;
    public long q;
    public long r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f13102t;
    public LinearLayout u;
    public LongPressLayout v;
    public TextView w;
    public final C425730Gfw x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void i2() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BriefDraftPreviewHolder$editDraft$1(this, null), 2, null);
    }

    public final AwemeDraft j2() {
        AwemeDraft awemeDraftLIZIZ = this.G;
        if (awemeDraftLIZIZ == null) {
            BriefAwemeDraft briefAwemeDraft = this.a;
            if (briefAwemeDraft != null) {
                awemeDraftLIZIZ = C426060GgT.LIZIZ(briefAwemeDraft);
            } else {
                awemeDraftLIZIZ = null;
            }
            this.G = awemeDraftLIZIZ;
        }
        return awemeDraftLIZIZ;
    }

    public final Pair<AVMusic, Integer> k2() {
        AwemeDraft awemeDraftJ2 = j2();
        AVMusic aVMusicM967clone = null;
        int iLJJZZIII = 0;
        if (awemeDraftJ2 == null) {
            return new Pair<>(null, 0);
        }
        if (awemeDraftJ2.LLJJIII()) {
            return new Pair<>(null, 0);
        }
        AVMusic aVMusicLJJZ = awemeDraftJ2.LJJZ();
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
            sb.append(awemeDraftJ2.LJJZZIII());
            sb.append(']');
            C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
            iLJJZZIII = awemeDraftJ2.LJJZZIII();
        }
        return new Pair<>(aVMusicM967clone, Integer.valueOf(iLJJZZIII));
    }

    public final void m2() {
        if (DraftBoxSupportsAIAndTemplateReshoot.LIZIZ()) {
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this.E);
            }
        } else {
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this.D);
            }
        }
        LinearLayout linearLayout3 = this.i;
        if (linearLayout3 != null) {
            ViewExKt.LIZIZ(((Number) this.A.getValue()).intValue(), linearLayout3);
        }
        LinearLayout linearLayout4 = this.i;
        if (linearLayout4 != null) {
            linearLayout4.setBackground(AppCompatResources.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f08058a));
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextColor(-1);
            textView.setText(this.itemView.getContext().getText(R.string.__res_0x7f117340));
        }
    }

    public final void h2() {
        String strLIZ;
        String strLIZLLL;
        boolean zContains$default;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDraweeView simpleDraweeView = this.g;
        if (simpleDraweeView != null) {
            simpleDraweeView.setTag(this.a.LIZIZ());
        }
        CoverLoadType coverLoadType = CoverLoadType.FILE;
        C425890GgC c425890GgC = this.F;
        String strLIZ2 = null;
        if (c425890GgC != null) {
            strLIZ = c425890GgC.LIZ();
        } else {
            strLIZ = null;
        }
        if (FileUtils.LIZ(strLIZ)) {
            Intrinsics.checkNotNull(strLIZ);
            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) this.a.LIZIZ(), false, 2, (Object) null);
            C425890GgC c425890GgC2 = this.F;
            if (c425890GgC2 != null) {
                strLIZ2 = c425890GgC2.LIZ();
            }
        } else {
            C425890GgC c425890GgC3 = this.F;
            if (c425890GgC3 != null) {
                strLIZLLL = DraftCoverExtKt.LIZLLL(c425890GgC3);
            } else {
                strLIZLLL = null;
            }
            zContains$default = true;
            if (FileUtils.LIZ(strLIZLLL)) {
                coverLoadType = CoverLoadType.BACKUP;
                strLIZ2 = strLIZLLL;
            } else {
                coverLoadType = CoverLoadType.NONE;
                zContains$default = true;
            }
        }
        if (StringExtKt.isNotNullOrEmpty(strLIZ2)) {
            Set<String> set = DraftBoxMob.LIZ;
            BriefAwemeDraft mData = this.a;
            Intrinsics.checkNotNullExpressionValue(mData, "mData");
            DraftBoxMob.LIZJ(true, coverLoadType, jCurrentTimeMillis, mData, zContains$default);
            AVFrescoHelper.bindImage(this.g, Uri.fromFile(new File(strLIZ2)).toString(), ((Number) this.y.getValue()).intValue(), (((Number) this.y.getValue()).intValue() * 4) / 3);
            return;
        }
        SimpleDraweeView simpleDraweeView2 = this.g;
        if (simpleDraweeView2 == null) {
            return;
        }
        simpleDraweeView2.setImageResource(R.color.__res_0x7f061728);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2() {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder.o2():void");
    }

    @Override // X.InterfaceC426000GgN
    public final void LLIIII(long j) {
        this.r = j;
    }

    @Override // X.InterfaceC426000GgN
    public final void t(boolean z) {
        this.f = z;
    }

    public final void l2(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC426000GgN
    public final void G0(boolean z) {
        CheckBox checkBox = this.h;
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
        o2();
    }

    public final void q2(View view) {
        if (view != null && view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public final void p2(int i) {
        C0JX3 c0jx3AigcDraftService;
        Triple triple;
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (c0jx3AigcDraftService = orNull.aigcDraftService()) != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String statusTag = c0jx3AigcDraftService.getStatusTag(context, Integer.valueOf(i), false);
            if (statusTag != null && !StringsKt__StringsKt.isBlank(statusTag)) {
                if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 4}).contains(Integer.valueOf(i))) {
                    if (DraftBoxSupportsAIAndTemplateReshoot.LIZIZ()) {
                        LinearLayout linearLayout2 = this.i;
                        if (linearLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this.E);
                        }
                        triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f08058a), Integer.valueOf(R.drawable.__res_0x7f0825e6), -1);
                    } else if (DraftBoxSupportsAIAndTemplateReshoot.LIZ()) {
                        LinearLayout linearLayout3 = this.i;
                        if (linearLayout3 != null) {
                            ViewExKt.LIZIZ(((Number) this.z.getValue()).intValue(), linearLayout3);
                        }
                        q2(this.l);
                        triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f08058c), Integer.valueOf(R.drawable.__res_0x7f0825e6), -1);
                    } else {
                        triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f08058b), Integer.valueOf(R.drawable.__res_0x7f0825e4), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
                    }
                } else if (!DraftBoxSupportsAIAndTemplateReshoot.LIZIZ() && !DraftBoxSupportsAIAndTemplateReshoot.LIZ()) {
                    triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f08058a), Integer.valueOf(R.drawable.__res_0x7f0825e6), -1);
                } else {
                    LinearLayout linearLayout4 = this.i;
                    if (linearLayout4 != null) {
                        ViewExKt.LIZIZ(((Number) this.z.getValue()).intValue(), linearLayout4);
                    }
                    triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f08058c), Integer.valueOf(R.drawable.__res_0x7f0825e6), -1);
                }
                int iIntValue = ((Number) triple.getFirst()).intValue();
                int iIntValue2 = ((Number) triple.getSecond()).intValue();
                int iIntValue3 = ((Number) triple.getThird()).intValue();
                LinearLayout linearLayout5 = this.i;
                if (linearLayout5 != null) {
                    linearLayout5.setBackground(AppCompatResources.getDrawable(this.itemView.getContext(), iIntValue));
                }
                ImageView imageView = this.k;
                if (imageView != null) {
                    imageView.setImageResource(iIntValue2);
                }
                TextView textView = this.j;
                if (textView != null) {
                    textView.setTextColor(iIntValue3);
                    textView.setText(statusTag);
                }
                q2(this.i);
                return;
            }
        }
        l2(this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x019c  */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View$OnClickListener, com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View$OnClickListener, com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$reShootLLClickListener$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BriefDraftPreviewHolder(final android.view.View r7, java.util.Map<android.widget.ImageView, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r8, boolean r9, boolean r10, X.InterfaceC415940GCn<? extends com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft> r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder.<init>(android.view.View, java.util.Map, boolean, boolean, X.0GCn):void");
    }
}
