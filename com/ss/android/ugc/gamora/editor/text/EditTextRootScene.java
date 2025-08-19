package com.ss.android.ugc.gamora.editor.text;

import X.AbstractC2274651Dts;
import X.C0R1K;
import X.C0S1H;
import X.C0SFV;
import X.C0TMS;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C513500JyD;
import X.C535310KsI;
import X.C693630R2o;
import X.C694510R5y;
import X.C701690RXo;
import X.C701970RYq;
import X.C703480Rbr;
import X.C739590St0;
import X.C751360TSp;
import X.InterfaceC680210QfQ;
import X.InterfaceC709620Rll;
import X.InterfaceC715670RvW;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC719620S4n;
import X.InterfaceC719860S5l;
import X.InterfaceC719990S5y;
import X.InterfaceC720000S5z;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.app.Application;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.gamora.editor.text.content.InteractInfo;
import com.ss.android.ugc.gamora.editor.text.content.TextContentData;
import com.ss.android.ugc.gamora.editor.text.preview.TextEditingMusicController;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.HotspotInfoStruct;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class EditTextRootScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ, InterfaceC715670RvW {
    public final ObjectContainer a;
    public VideoPublishEditModel b;
    public final CompositeDisposable c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Keva k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13882m;
    public C0SFV n;
    public final Lazy o;

    @Override // X.InterfaceC715670RvW
    public final void LLILZ(String path, int i, int i2, AVMusic aVMusic, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        this.f13882m = false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        this.f13882m = true;
    }

    public final InterfaceC720000S5z LLJJL() {
        return (InterfaceC720000S5z) this.h.getValue();
    }

    public final InterfaceC716520Rwt LLJLIL() {
        return (InterfaceC716520Rwt) this.e.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LLJJJ() {
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel.getPOIModel() != null) {
            VideoPublishEditModel videoPublishEditModel2 = this.b;
            if (videoPublishEditModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel2 = null;
            }
            videoPublishEditModel2.setCommerceModel(null);
        }
    }

    public final void LLJLLIL() {
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskLayout");
            view = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 331));
        valueAnimatorOfFloat.start();
    }

    public final void LLJLLL() {
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskLayout");
            view = null;
        }
        view.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 332));
        valueAnimatorOfFloat.start();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
        C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
        C2268221DjV.LIZ().LJLJLLL().LJJJJJL().LJ();
    }

    public final void P10() {
        VideoPublishEditModel videoPublishEditModel = this.b;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        EditOriginTextModel originTextModel = videoPublishEditModel.getOriginTextModel();
        if (originTextModel != null && originTextModel.getEnableSetShowInProfile()) {
            VideoPublishEditModel videoPublishEditModel3 = this.b;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            boolean z = !videoPublishEditModel3.getEditPermissionModel().getShouldHideInMyWorks();
            VideoPublishEditModel videoPublishEditModel4 = this.b;
            if (videoPublishEditModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
            } else {
                videoPublishEditModel2 = videoPublishEditModel4;
            }
            EditOriginTextModel originTextModel2 = videoPublishEditModel2.getOriginTextModel();
            if (originTextModel2 != null && originTextModel2.getChangeShowInProfile()) {
                this.k.storeBoolean("custom_origin_text_publish_to_editor", z);
            }
            CreativeMonitorExperiment.LJII("trending_detail_page_publish_show_choice", new ALambdaS87S0110000_17(this, z, 29));
        }
    }

    public final void LLJJIJIIJIL() {
        int duration;
        View viewMe0 = LLJJL().me0();
        if (viewMe0 == null) {
            return;
        }
        C0S1H c0s1h = (C0S1H) LLJLIL().Ll().getValue();
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 5000;
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "origin_text", "get bitmap");
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        String str = (String) TextUtil.LIZLLL(viewMe0, videoPublishEditModel.getEditContextModel().getCreationId()).getFirst();
        if (!FileUtils.LIZJ(str)) {
            C535310KsI.LIZIZ("publish makeSnapShot error");
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        int i = options.outHeight;
        if (i <= 0) {
            i = 1920;
        }
        int i2 = options.outWidth;
        if (i2 <= 0) {
            i2 = 1080;
        }
        long j = duration;
        EditPreviewInfo editPreviewInfoLIZ = new C701970RYq(i2, i, 12).LIZ(new EditVideoSegment("", null, new VideoFileInfo(i2, i, j, 30, 0, -1, -1, -1, 30, false, 0, 0)));
        VideoPublishEditModel videoPublishEditModel2 = this.b;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        videoPublishEditModel2.setPreviewInfo(editPreviewInfoLIZ);
        int i3 = i2;
        CanvasVideoData canvasVideoData = new CanvasVideoData(CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(str, 0L, j)), null, new CanvasExtra(0, 0, i3, i, duration, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null), null, false, null);
        canvasVideoData.setPhotoPath(CollectionsKt__CollectionsJVMKt.listOf(str));
        VideoPublishEditModel videoPublishEditModel3 = this.b;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel3 = null;
        }
        videoPublishEditModel3.canvasVideoData = canvasVideoData;
        VideoPublishEditModel videoPublishEditModel4 = this.b;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel4 = null;
        }
        videoPublishEditModel4.setVideoCoverPath(str);
        VideoPublishEditModel videoPublishEditModel5 = this.b;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        videoPublishEditModel5.categoryDa = 2;
        VideoPublishEditModel videoPublishEditModel6 = this.b;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel6 = null;
        }
        LLJJJIL(videoPublishEditModel6);
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        VideoPublishEditModel videoPublishEditModel7 = this.b;
        if (videoPublishEditModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel7 = null;
        }
        C751360TSp.LJIIJ(application, videoPublishEditModel7);
        VideoPublishEditModel videoPublishEditModel8 = this.b;
        if (videoPublishEditModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel8 = null;
        }
        if (videoPublishEditModel8.isEditPageIMShare()) {
            VideoPublishEditModel videoPublishEditModel9 = this.b;
            if (videoPublishEditModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel9 = null;
            }
            videoPublishEditModel9.setIsImageEditMode(false);
        }
        LLJJJ();
    }

    public EditTextRootScene(ObjectContainer activityIOCContainer) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        this.a = activityIOCContainer;
        this.c = new CompositeDisposable();
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC716750RxG.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC719990S5y.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC709620Rll.class);
        this.j = GamoraAlsExtKt.LIZ(this, InterfaceC719620S4n.class);
        Object objLJII = activityIOCContainer.LJII(null, Keva.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.k = (Keva) objLJII;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1033));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLJJIJIL(kotlin.coroutines.Continuation<? super kotlin.Unit> r38) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.EditTextRootScene.LLJJIJIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LLJJJIL(VideoPublishEditModel videoPublishEditModel) {
        String content;
        List<InteractInfo> interactInfo;
        float duration;
        C0SFV c0sfv = this.n;
        if (c0sfv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoSizeProvider");
            c0sfv = null;
        }
        c0sfv.updateCompiledSize(false, true);
        EditOriginTextModel originTextModel = videoPublishEditModel.getOriginTextModel();
        if (originTextModel != null && (content = originTextModel.getContent()) != null && content.length() != 0 && (interactInfo = ((TextContentData) GsonProtectorUtils.fromJson(new Gson(), content, TextContentData.class)).getInteractInfo()) != null && !interactInfo.isEmpty()) {
            PointF pointF = new PointF(0.5f, 0.5f);
            PointF pointF2 = new PointF(1.0f, 1.0f);
            C0S1H c0s1h = (C0S1H) LLJLIL().Ll().getValue();
            if (c0s1h != null) {
                duration = c0s1h.getDuration();
            } else {
                duration = 0.0f;
            }
            InteractStickerStruct interactStickerStructLIZ = C739590St0.LIZ(13, 0.0f, 1.0f, pointF, pointF2, 0.0f, duration, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (InteractInfo interactInfo2 : interactInfo) {
                TextInteractionStickerStruct textInteractionStickerStruct = new TextInteractionStickerStruct();
                String str = "";
                if (interactInfo2.getType() == 1) {
                    textInteractionStickerStruct.type = 1;
                    MentionStruct mentionStruct = new MentionStruct();
                    String name = interactInfo2.getName();
                    if (name == null) {
                        name = "";
                    }
                    mentionStruct.setUsername(name);
                    String uid = interactInfo2.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    mentionStruct.setSecUid(uid);
                    String id = interactInfo2.getId();
                    if (id == null) {
                        id = "";
                    }
                    mentionStruct.setUserId(id);
                    textInteractionStickerStruct.mentionInfo = mentionStruct;
                } else if (interactInfo2.getType() == 2) {
                    textInteractionStickerStruct.type = 2;
                    HashtagStruct hashtagStruct = new HashtagStruct();
                    hashtagStruct.setHashtagId(interactInfo2.getId());
                    hashtagStruct.setHashtagName(interactInfo2.getName());
                    textInteractionStickerStruct.hashtagInfo = hashtagStruct;
                } else if (interactInfo2.getType() == 3) {
                    textInteractionStickerStruct.type = 3;
                    HotspotInfoStruct hotspotInfoStruct = new HotspotInfoStruct();
                    hotspotInfoStruct.hotspotText = interactInfo2.getName();
                    hotspotInfoStruct.hotspotId = interactInfo2.getId();
                    textInteractionStickerStruct.hotspotInfo = hotspotInfoStruct;
                }
                arrayList.add(textInteractionStickerStruct);
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                if (interactInfo2.getType() == 1) {
                    textExtraStruct.setType(0);
                    textExtraStruct.setStart(interactInfo2.getStart());
                    textExtraStruct.setEnd(interactInfo2.getEnd());
                    String uid2 = interactInfo2.getUid();
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    textExtraStruct.setSecUid(uid2);
                    String id2 = interactInfo2.getId();
                    if (id2 != null) {
                        str = id2;
                    }
                    textExtraStruct.setUserId(str);
                } else if (interactInfo2.getType() == 2) {
                    textExtraStruct.setType(1);
                    textExtraStruct.setStart(interactInfo2.getStart());
                    textExtraStruct.setEnd(interactInfo2.getEnd());
                    textExtraStruct.setCid(interactInfo2.getId());
                    textExtraStruct.setHashTagName(interactInfo2.getName());
                } else if (interactInfo2.getType() == 3) {
                    textExtraStruct.setType(12);
                    textExtraStruct.setStart(interactInfo2.getStart());
                    textExtraStruct.setEnd(interactInfo2.getEnd());
                    textExtraStruct.sentenceId = interactInfo2.getId();
                    textExtraStruct.hotspotText = interactInfo2.getName();
                }
                arrayList2.add(textExtraStruct);
            }
            interactStickerStructLIZ.setIndex(6);
            interactStickerStructLIZ.setTextInteraction(arrayList);
            videoPublishEditModel.setMainBusinessData(C0TMS.LJIJI(videoPublishEditModel.getMainBusinessContext(), CollectionsKt__CollectionsJVMKt.listOf(interactStickerStructLIZ), InteractTrackPage.TRACK_PAGE_EDIT));
            EditOriginTextModel originTextModel2 = videoPublishEditModel.getOriginTextModel();
            if (originTextModel2 != null) {
                originTextModel2.setTextExtra(arrayList2);
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        InterfaceC716300RwX interfaceC716300RwX;
        C694510R5y c694510R5yF10;
        InterfaceC716300RwX interfaceC716300RwX2;
        MutableLiveData mutableLiveDataSi0;
        super.onActivityCreated(bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ldf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Object objLJII = this.a.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.b = (VideoPublishEditModel) objLJII;
        Object objLJII2 = this.a.LJII(null, C0SFV.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        this.n = (C0SFV) objLJII2;
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 866), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 867));
        ((InterfaceC719860S5l) this.d.getValue()).Wj0().observe(this, new AObjectS155S0100000_17(this, 125));
        LLJLIL().ax0().observe(this, new C513500JyD(new ALambdaS901S0100000_17(this, 863)));
        InterfaceC716520Rwt interfaceC716520RwtLLJLIL = LLJLIL();
        if ((interfaceC716520RwtLLJLIL instanceof InterfaceC716300RwX) && (interfaceC716300RwX2 = (InterfaceC716300RwX) interfaceC716520RwtLLJLIL) != null && (mutableLiveDataSi0 = interfaceC716300RwX2.si0()) != null) {
            mutableLiveDataSi0.observe(this, new C513500JyD(new ALambdaS901S0100000_17(this, 864)));
        }
        LLJLIL().K31().observe(this, new C513500JyD(new ALambdaS901S0100000_17(this, 865)));
        InterfaceC716520Rwt interfaceC716520RwtLLJLIL2 = LLJLIL();
        if ((interfaceC716520RwtLLJLIL2 instanceof InterfaceC716300RwX) && (interfaceC716300RwX = (InterfaceC716300RwX) interfaceC716520RwtLLJLIL2) != null && (c694510R5yF10 = interfaceC716300RwX.F10()) != null) {
            c694510R5yF10.observe(this, new AObjectS287S0100000_17(this, 163));
        }
        ((InterfaceC719990S5y) this.g.getValue()).jL().observe(this, new C513500JyD(new ALambdaS900S0100000_16(this, 1194)));
        LLJJL().F2().observe(this, new AObjectS287S0100000_17(this, 164));
        Object objLJII3 = getDiContainer().LJII(null, StaticImageVideoAutoMusicLoader.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "get(...)");
        ((StaticImageVideoAutoMusicLoader) objLJII3).LJIIIZ = !C703480Rbr.LIZ();
        if (C701690RXo.LJ().LIZ != null) {
            ((TextEditingMusicController) this.o.getValue()).LJI();
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ead, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
