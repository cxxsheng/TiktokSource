package com.ss.android.ugc.gamora.recorder.inspire;

import X.C04AB;
import X.C1660490tCe;
import X.C1797010wkq;
import X.C424230GdW;
import X.C424280Gdb;
import X.InterfaceC1797070wkw;
import android.content.Context;
import android.view.TextureView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.setting.InspireTabEffectSupportVideoCover;
import com.ss.android.ugc.aweme.setting.InspireTabItemUIOptimize;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InspireVideoCoverController {
    public final InspireCategory LIZ;
    public final Function0<InspireCategory> LIZIZ;
    public final int LIZJ;
    public RecyclerView LIZLLL;
    public InterfaceC1797070wkw LJ;
    public volatile int LJFF;
    public volatile String LJI;
    public final List<C1797010wkq> LJII;
    public final List<C1797010wkq> LJIIIIZZ;
    public final Function1<C1797010wkq, VideoEngineCallback> LJIIIZ;
    public final InspireVideoCoverPlayer LJIIJ;

    public final void LJI() {
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab = ");
        sb.append(this.LIZ.getName());
        sb.append(", [releaseAllEngine] .......");
        ToolsLogUtil.i(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
        this.LJFF = -1;
        this.LJI = "";
        this.LJIIJ.LIZIZ();
    }

    public static boolean LJIIIIZZ(MaterialDetail materialDetail) {
        boolean z;
        Aweme aweme;
        Aweme aweme2;
        List<ImageUrlStruct> list;
        Video video;
        List<BitRate> bitRate;
        int type = materialDetail.getType();
        if (type != InspirationMaterialType.Effect.getType() && type != InspirationMaterialType.AigcEffect.getType()) {
            if (type != InspirationMaterialType.ImageTemplate.getType()) {
                return true;
            }
        } else {
            if (C424280Gdb.LIZ(materialDetail)) {
                return false;
            }
            Aweme aweme3 = materialDetail.getAweme();
            if (aweme3 != null && aweme3.getAwemeType() == 68 && (aweme2 = materialDetail.getAweme()) != null && (list = aweme2.images) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ImageUrlStruct imageUrlStruct = (ImageUrlStruct) next;
                    if (C1660490tCe.LJI(imageUrlStruct) && (video = imageUrlStruct.video) != null && (bitRate = video.getBitRate()) != null && !bitRate.isEmpty()) {
                        if (next != null) {
                            z = true;
                        }
                    }
                }
                z = false;
                if (!InspireTabEffectSupportVideoCover.INSTANCE.getValue()) {
                }
            } else {
                z = false;
                if (!InspireTabEffectSupportVideoCover.INSTANCE.getValue() && (((aweme = materialDetail.getAweme()) != null && aweme.mediaType == 4) || z)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LIZLLL(String callFrom) {
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[pauseCurrentPlaying], tab = ");
        sb.append(this.LIZ.getName());
        sb.append(",  pos = ");
        sb.append(this.LJFF);
        sb.append(", id = ");
        sb.append(this.LJI);
        sb.append(" callFrom = ");
        sb.append(callFrom);
        ToolsLogUtil.i(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
        if (this.LJFF != -1 && !Intrinsics.areEqual(this.LJI, "")) {
            InspireVideoCoverPlayer inspireVideoCoverPlayer = this.LJIIJ;
            String id = this.LJI;
            int i = this.LJFF;
            inspireVideoCoverPlayer.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            TTVideoEngine tTVideoEngine = inspireVideoCoverPlayer.LIZJ.get(id);
            if (tTVideoEngine != null) {
                tTVideoEngine.pause();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[player pause]....id = ");
            sb2.append(id);
            sb2.append("...pos = ");
            sb2.append(i);
            sb2.append(", currentVideoEngine = ");
            sb2.append(System.identityHashCode(tTVideoEngine));
            ToolsLogUtil.d(recordInspire, "InspireVideoCoverPlayer", StringBuilderCache.release(sb2));
            return;
        }
        ((ArrayList) this.LJII).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C1797010wkq r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController.LJFF(X.0wkq):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController.LIZIZ(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        if (r5 != 3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C1797010wkq r11) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController.LJIIIZ(X.0wkq):void");
    }

    public static String LIZJ(MaterialDetail materialDetail, int i) {
        NewFaceStickerBean effect;
        String string;
        TemplateResponseItem template;
        if (materialDetail.getType() == InspirationMaterialType.Effect.getType() || materialDetail.getType() == InspirationMaterialType.AigcEffect.getType() ? (effect = materialDetail.getEffect()) == null || (string = effect.id) == null : (template = materialDetail.getTemplate()) == null || (string = Long.valueOf(template.getId()).toString()) == null) {
            string = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final void LJII(RecyclerView recyclerView, InterfaceC1797070wkw playListener) {
        InspireRVAdapter inspireRVAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        this.LIZLLL = recyclerView;
        this.LJ = playListener;
        RecyclerView recyclerView2 = this.LIZLLL;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        if (recyclerView2.getVisibility() == 0) {
            if (this.LJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlayListener");
            }
            RecyclerView recyclerView3 = this.LIZLLL;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0wkx
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView4, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                    if (i == 0) {
                        this.a.LIZIZ("scroll");
                    }
                }
            });
            RecyclerView recyclerView4 = this.LIZLLL;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView4 = null;
            }
            RecyclerView.Adapter adapter = recyclerView4.getAdapter();
            if ((adapter instanceof InspireRVAdapter) && (inspireRVAdapter = (InspireRVAdapter) adapter) != null) {
                inspireRVAdapter.LLLLJI(new ALambdaS919S0100000_35(this, 221));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[PHI: r0
      0x0053: PHI (r0v16 com.ss.android.ugc.aweme.feed.model.Video) = (r0v13 com.ss.android.ugc.aweme.feed.model.Video), (r0v26 com.ss.android.ugc.aweme.feed.model.Video) binds: [B:16:0x0051, B:12:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4, X.C1797010wkq r5) {
        /*
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            int r1 = r0.getType()
            java.lang.String r0 = "material_type"
            r4.appendParam(r0, r1)
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem r0 = r0.getTemplate()
            r1 = 0
            if (r0 == 0) goto L81
            long r2 = r0.getId()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L1c:
            java.lang.String r0 = "effect_id"
            r4.appendParam(r0, r2)
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            int r2 = r0.getType()
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.Effect
            int r0 = r0.getType()
            if (r2 == r0) goto L74
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.AigcEffect
            int r0 = r0.getType()
            if (r2 == r0) goto L74
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem r0 = r0.getTemplate()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 != 0) goto L53
        L45:
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
        L51:
            if (r0 == 0) goto L65
        L53:
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r0.getPlayAddr()
            if (r0 == 0) goto L65
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L65
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r1 = (java.lang.String) r1
        L65:
            java.lang.String r0 = "video_url"
            r4.appendParam(r0, r1)
            java.lang.String r1 = r5.LJII
            java.lang.String r0 = "trigger_method"
            r4.appendParam(r0, r1)
            return
        L74:
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            goto L51
        L81:
            com.ss.android.ugc.aweme.inspire.model.MaterialDetail r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.getEffect()
            if (r0 == 0) goto L8c
            java.lang.String r2 = r0.id
            goto L1c
        L8c:
            r2 = r1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.0wkq):void");
    }

    public final void LJ(Integer num, String str) {
        Object next;
        String str2;
        NewFaceStickerBean effect;
        TemplateResponseItem template;
        String title;
        C424230GdW c424230GdW;
        TextureView textureView;
        if (((ArrayList) this.LJII).isEmpty()) {
            return;
        }
        String str3 = null;
        if (((ArrayList) this.LJII).size() == 1) {
            ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[playNextItemInCandidates], tab = ");
            sb.append(this.LIZ.getName());
            sb.append(", next = this");
            ToolsLogUtil.i(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
            C1797010wkq c1797010wkq = (C1797010wkq) ((ArrayList) this.LJII).get(0);
            c1797010wkq.getClass();
            c1797010wkq.LJII = "auto_play";
            RecyclerView recyclerView = this.LIZLLL;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(c1797010wkq.LIZLLL);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C424230GdW) && (c424230GdW = (C424230GdW) viewHolderFindViewHolderForAdapterPosition) != null && (textureView = c424230GdW.a) != null) {
                textureView.setVisibility(0);
            }
            this.LJIIJ.LIZJ(c1797010wkq.LIZLLL, num, c1797010wkq.LIZ);
            this.LJI = c1797010wkq.LIZ;
            this.LJFF = c1797010wkq.LIZLLL;
            return;
        }
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!Intrinsics.areEqual(((C1797010wkq) next).LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1797010wkq c1797010wkq2 = (C1797010wkq) next;
        if (c1797010wkq2 != null) {
            c1797010wkq2.LJII = "auto_play";
        }
        ToolsLogBusiness.RecordInspire recordInspire2 = ToolsLogBusiness.RecordInspire.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[playNextItemInCandidates], tab = ");
        sb2.append(this.LIZ.getName());
        sb2.append(", lastId = ");
        sb2.append(str);
        sb2.append(", next = ");
        if (c1797010wkq2 != null) {
            str2 = c1797010wkq2.LIZ;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(",  next = ");
        if (c1797010wkq2 != null) {
            MaterialDetail materialDetail = c1797010wkq2.LIZIZ;
            if (materialDetail != null && (template = materialDetail.getTemplate()) != null && (title = template.getTitle()) != null) {
                str3 = title;
            } else {
                MaterialDetail materialDetail2 = c1797010wkq2.LIZIZ;
                if (materialDetail2 != null && (effect = materialDetail2.getEffect()) != null) {
                    str3 = effect.name;
                }
            }
        }
        sb2.append(str3);
        ToolsLogUtil.i(recordInspire2, "InspireVideoCoverController", StringBuilderCache.release(sb2));
        if (c1797010wkq2 != null) {
            LJFF(c1797010wkq2);
        }
    }

    public InspireVideoCoverController(Context context, InspireCategory category, Function0<InspireCategory> function0) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = category;
        this.LIZIZ = function0;
        InspireTabItemUIOptimize inspireTabItemUIOptimize = InspireTabItemUIOptimize.INSTANCE;
        if (inspireTabItemUIOptimize.useItemViewStrategy1()) {
            fLIZ = C04AB.LIZ(context, 6.0f);
        } else if (inspireTabItemUIOptimize.useItemEffectExtraInfo2()) {
            fLIZ = C04AB.LIZ(context, 2.0f);
        } else {
            fLIZ = C04AB.LIZ(context, 4.0f);
        }
        this.LIZJ = (int) fLIZ;
        this.LJFF = -1;
        this.LJI = "";
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        ALambdaS919S0100000_35 aLambdaS919S0100000_35 = new ALambdaS919S0100000_35(this, 222);
        this.LJIIIZ = aLambdaS919S0100000_35;
        this.LJIIJ = new InspireVideoCoverPlayer(context, aLambdaS919S0100000_35);
    }
}
