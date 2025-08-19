package com.ss.android.ugc.gamora.recorder.dockbar.v2;

import X.AbstractC2274651Dts;
import X.C0GU8;
import X.C0QLV;
import X.C0RDK;
import X.C0RJ2;
import X.C1386110m46;
import X.C1386130m48;
import X.C1473905j4;
import X.C2268221DjV;
import X.C2276541Dwv;
import X.C428370GkC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680600Qg3;
import X.C681420QhN;
import X.C681580Qhd;
import X.C681810Qi0;
import X.C682110QiU;
import X.C682150QiY;
import X.C682160QiZ;
import X.C682170Qia;
import X.C683750Ql8;
import X.C687690QrU;
import X.C689040Qtf;
import X.C690140QvR;
import X.C690170QvU;
import X.C692300Qyv;
import X.C692320Qyx;
import X.C694510R5y;
import X.C699860RQn;
import X.C701690RXo;
import X.InterfaceC1386040m3z;
import X.InterfaceC680210QfQ;
import X.InterfaceC681950QiE;
import X.InterfaceC682210Qie;
import X.InterfaceC682220Qif;
import X.InterfaceC682880Qjj;
import X.InterfaceC684500QmL;
import X.InterfaceC685160QnP;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC686280QpD;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688810QtI;
import X.InterfaceC689590QuY;
import X.InterfaceC700130RRo;
import Y.AObjectS285S0100000_14;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.PropReplaceService;
import com.ss.android.ugc.aweme.property.RecordDockerBarFixFontScale;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.ToolbarPrompt;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.services.superentrance.SuperEntranceEvent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.aweme.shortvideo.widget.TouchSensitiveRelativeLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.InjectHelper;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumView;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordDockBarSceneV2;
import com.ss.android.ugc.gamora.recorder.smartscan.tips.TipsType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class RecordDockBarSceneV2 extends AbstractC2274651Dts implements InterfaceC680210QfQ, InterfaceC686280QpD {
    public static final /* synthetic */ KProperty<Object>[] L;
    public TextView A;
    public DuxTextView B;
    public InterfaceC1386040m3z C;
    public RecordAlbumView D;
    public final Lazy E;
    public final int F;
    public final int G;
    public final int H;
    public final InterfaceC682220Qif I;

    /* renamed from: J, reason: collision with root package name */
    public final C682110QiU f13988J;
    public int K;
    public final ObjectContainer a;
    public final C692300Qyv<Integer> b;
    public final C692300Qyv<Integer> c;
    public final C694510R5y<Unit> d;
    public final C689040Qtf<Pair<Boolean, Boolean>> e;
    public final C682150QiY f;
    public final InterfaceC682210Qie g;
    public final C694510R5y<Unit> h;
    public final C694510R5y i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680600Qg3 l;

    /* renamed from: m, reason: collision with root package name */
    public final C682160QiZ f13989m;
    public final C682170Qia n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C681420QhN s;

    /* renamed from: t, reason: collision with root package name */
    public RecordStickerEntrancePresenter f13990t;
    public TouchSensitiveRelativeLayout u;
    public ViewGroup v;
    public ViewGroup w;
    public TabHost x;
    public RemoteImageView y;
    public RemoteImageView z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC689590QuY LLJJIJIL() {
        return (InterfaceC689590QuY) this.p.getValue(this, L[6]);
    }

    public final InterfaceC687550QrG LLJJJ() {
        return (InterfaceC687550QrG) this.k.getValue(this, L[1]);
    }

    public final ViewGroup LLJJJIL() {
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("effectContainer");
        return null;
    }

    public final InterfaceC687510QrC LLJJL() {
        return (InterfaceC687510QrC) this.r.getValue(this, L[8]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.j.getValue(this, L[0]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        RecordAlbumView recordAlbumView = this.D;
        if (recordAlbumView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView = null;
        }
        recordAlbumView.setLoadedImage(false);
        super.onPause();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        RecordAlbumView recordAlbumView = this.D;
        if (recordAlbumView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView = null;
        }
        recordAlbumView.LIZLLL();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        MutableLiveData mutableLiveDataBV;
        super.onDestroyView();
        InterfaceC685160QnP interfaceC685160QnP = (InterfaceC685160QnP) this.f13989m.getValue(this, L[3]);
        if (interfaceC685160QnP != null && (mutableLiveDataBV = interfaceC685160QnP.BV()) != null) {
            mutableLiveDataBV.removeObserver(this.f13988J.LIZLLL);
        }
        RecordStickerEntrancePresenter recordStickerEntrancePresenter = this.f13990t;
        if (recordStickerEntrancePresenter != null) {
            recordStickerEntrancePresenter.LJIIJJI.dispose();
        }
    }

    public final void LLILLIZIL() {
        Effect currentEffect;
        InterfaceC685810QoS interfaceC685810QoS;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerModule iStickerModule = (IStickerModule) this.l.getValue(this, L[2]);
        if (iStickerModule != null && (interfaceC700130RRoB = iStickerModule.B()) != null) {
            currentEffect = interfaceC700130RRoB.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if ((C699860RQn.LJIJJ(currentEffect) || (C699860RQn.LJIL(currentEffect) && !C701690RXo.LJ().LJIIJJI)) && (interfaceC685810QoS = (InterfaceC685810QoS) this.a.LJIILIIL(null, InterfaceC685810QoS.class)) != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null) {
            interfaceC688810QtIIH0.T5(true);
        }
    }

    public final void LLJJIJIIJIL() {
        final RecordAlbumView recordAlbumView = this.D;
        UploadButton uploadButton = null;
        if (recordAlbumView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView = null;
        }
        recordAlbumView.getClass();
        if (C683750Ql8.LJFF()) {
            UploadButton uploadButton2 = recordAlbumView.c;
            if (uploadButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                uploadButton2 = null;
            }
            if (uploadButton2.getVisibility() == 0) {
                UploadButton uploadButton3 = recordAlbumView.c;
                if (uploadButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                    uploadButton3 = null;
                }
                TimonTransmit.android_view_View_post(uploadButton3, new Runnable() { // from class: X.0Qhc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeatureConfig featureConfig;
                        PageCamera pageCamera;
                        FeatureCamera feature;
                        FeatureCameraToolbar toolbar;
                        List<ToolbarPrompt> prompts;
                        Activity activity = recordAlbumView.q;
                        View view = null;
                        if (activity == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activity");
                            activity = null;
                        }
                        if (activity.isFinishing()) {
                            return;
                        }
                        FrameLayout frameLayout = recordAlbumView.b;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("uploadButtonContainer");
                            frameLayout = null;
                        }
                        if (frameLayout.getRotation() == 0.0f) {
                            UploadButton uploadButton4 = recordAlbumView.c;
                            if (uploadButton4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                                uploadButton4 = null;
                            }
                            if (uploadButton4.getVisibility() != 0) {
                                return;
                            }
                            CreativePermissionManager.LJJIIJ();
                            InjectHelper injectHelper = recordAlbumView.n;
                            if (injectHelper == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                                injectHelper = null;
                            }
                            if (injectHelper.LIZIZ().P5 == 19) {
                                return;
                            }
                            InjectHelper injectHelper2 = recordAlbumView.n;
                            if (injectHelper2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                                injectHelper2 = null;
                            }
                            if (injectHelper2.LIZIZ().P5 == 4) {
                                return;
                            }
                            InjectHelper injectHelper3 = recordAlbumView.n;
                            if (injectHelper3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                                injectHelper3 = null;
                            }
                            if (injectHelper3.LIZIZ().P5 == 21) {
                                return;
                            }
                            Activity activity2 = recordAlbumView.q;
                            if (activity2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("activity");
                                activity2 = null;
                            }
                            if (CreativePermissionManager.LJIIJJI(17, activity2)) {
                                return;
                            }
                            InjectHelper injectHelper4 = recordAlbumView.n;
                            if (injectHelper4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                                injectHelper4 = null;
                            }
                            Creation creation = injectHelper4.LIZIZ().U6;
                            if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (prompts = toolbar.getPrompts()) != null && (!prompts.isEmpty())) {
                                return;
                            }
                            RecordAlbumView recordAlbumView2 = recordAlbumView;
                            if (recordAlbumView2.f == null) {
                                Activity activity3 = recordAlbumView2.q;
                                if (activity3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                                    activity3 = null;
                                }
                                C1386130m48 c1386130m48 = new C1386130m48();
                                String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f110515);
                                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                                c1386110m46.LJIIL = strLIZJ;
                                c1386110m46.LIZIZ = 5000L;
                                c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#292929"));
                                c1386130m48.LIZ.LJ = true;
                                recordAlbumView2.f = CreativeStylePopoverFactory.LIZ(activity3, 1110, c1386130m48);
                            }
                            RecordAlbumView recordAlbumView3 = recordAlbumView;
                            InterfaceC1386040m3z interfaceC1386040m3z = recordAlbumView3.f;
                            if (interfaceC1386040m3z != null) {
                                View view2 = recordAlbumView3.d;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("ivUpload");
                                } else {
                                    view = view2;
                                }
                                interfaceC1386040m3z.LJIILIIL(view, 48, true);
                            }
                        }
                    }
                });
                return;
            }
        }
        CreativeMonitorExperiment.LJII("music_prop_recommend_conditions", new ALambdaS86S0110000_16(this, false, 51));
        final RecordAlbumView recordAlbumView2 = this.D;
        if (recordAlbumView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView2 = null;
        }
        recordAlbumView2.getClass();
        if (!C692320Qyx.LIZ()) {
            UploadButton uploadButton4 = recordAlbumView2.c;
            if (uploadButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
            } else {
                uploadButton = uploadButton4;
            }
            TimonTransmit.android_view_View_postDelayed(uploadButton, new Runnable() { // from class: X.0Qhb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecordAlbumView recordAlbumView3 = recordAlbumView2;
                    Activity activity = recordAlbumView3.q;
                    ObjectContainer objectContainer = null;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity = null;
                    }
                    if (!activity.isFinishing()) {
                        UploadButton uploadButton5 = recordAlbumView3.c;
                        if (uploadButton5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                            uploadButton5 = null;
                        }
                        if (uploadButton5.getVisibility() == 0) {
                            if (recordAlbumView3.g == null) {
                                Activity activity2 = recordAlbumView3.q;
                                if (activity2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                                    activity2 = null;
                                }
                                C1386130m48 c1386130m48 = new C1386130m48();
                                String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f112202);
                                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                                c1386110m46.LJIIL = strLIZJ;
                                c1386110m46.LIZIZ = 5000L;
                                c1386110m46.LJ = true;
                                recordAlbumView3.g = CreativeStylePopoverFactory.LIZ(activity2, 1112, c1386130m48);
                            }
                            FrameLayout frameLayout = recordAlbumView3.b;
                            if (frameLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("uploadButtonContainer");
                                frameLayout = null;
                            }
                            if (frameLayout.getRotation() == 0.0f) {
                                ObjectContainer objectContainer2 = recordAlbumView3.o;
                                if (objectContainer2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("diContainer");
                                    objectContainer2 = null;
                                }
                                Activity activity3 = recordAlbumView3.q;
                                if (activity3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                                    activity3 = null;
                                }
                                if (C0RJ2.LIZIZ(activity3, objectContainer2)) {
                                    UploadButton uploadButton6 = recordAlbumView3.c;
                                    if (uploadButton6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                                        uploadButton6 = null;
                                    }
                                    if (uploadButton6.getVisibility() == 0) {
                                        recordAlbumView3.i.LIZ.storeBoolean("upload_tip_show", true);
                                        InterfaceC1386040m3z interfaceC1386040m3z = recordAlbumView3.g;
                                        if (interfaceC1386040m3z != null) {
                                            View view = recordAlbumView3.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("ivUpload");
                                                view = null;
                                            }
                                            interfaceC1386040m3z.LJIILIIL(view, 48, true);
                                            CreativeMonitorExperiment.LJII("photo_music_toast_show", new ALambdaS900S0100000_16(recordAlbumView3, 1256));
                                            ObjectContainer objectContainer3 = recordAlbumView3.o;
                                            if (objectContainer3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("diContainer");
                                            } else {
                                                objectContainer = objectContainer3;
                                            }
                                            TipsType tipsType = TipsType.SINGLE_GRAPH_SUPPORT_MUSIC;
                                            Intrinsics.checkNotNullParameter(objectContainer, "<this>");
                                            Intrinsics.checkNotNullParameter(tipsType, "tipsType");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }, 100L);
        }
    }

    public final void LLJLIL() {
        Intent intent;
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            String stringExtra = intent.getStringExtra("extra_super_entrance_pop");
            if (!TextUtils.isEmpty(stringExtra)) {
                if (this.C == null) {
                    Activity activityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                    C1386130m48 c1386130m48 = new C1386130m48();
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    C1386110m46 c1386110m46 = c1386130m48.LIZ;
                    c1386110m46.LJIIL = stringExtra;
                    c1386110m46.LIZIZ = -1L;
                    this.C = CreativeStylePopoverFactory.LIZ(activityRequireActivity, 1111, c1386130m48);
                }
                RemoteImageView remoteImageView = this.y;
                if (remoteImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
                    remoteImageView = null;
                }
                TimonTransmit.android_view_View_postDelayed(remoteImageView, new Runnable() { // from class: X.0Qib
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecordDockBarSceneV2 recordDockBarSceneV2 = this.a;
                        InterfaceC1386040m3z interfaceC1386040m3z = recordDockBarSceneV2.C;
                        if (interfaceC1386040m3z != null) {
                            RemoteImageView remoteImageView2 = recordDockBarSceneV2.y;
                            if (remoteImageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
                                remoteImageView2 = null;
                            }
                            interfaceC1386040m3z.LJIILIIL(remoteImageView2, 48, true);
                        }
                    }
                }, 1000L);
                C428370GkC.LIZ(new SuperEntranceEvent(1, false));
            }
        }
        InterfaceC682220Qif interfaceC682220Qif = this.I;
        if (interfaceC682220Qif != null) {
            interfaceC682220Qif.LIZ();
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LLJJIJIIJIL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDockBarSceneV2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "aspectRatioAPiComponent", "getAspectRatioAPiComponent()Lcom/ss/android/ugc/gamora/recorder/aspectratio/AspectRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "quickUploadComponent", "getQuickUploadComponent()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "storyBaseRecordBottomTabComponent", "getStoryBaseRecordBottomTabComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/StoryBaseRecordBottomTabComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(RecordDockBarSceneV2.class, "dockerBarApi", "getDockerBarApi()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!RecordComponentsPerfExperiment.LIZ() && CreativePermissionManager.LJIIJJI(17, getActivity())) {
            AVPerformance.a.start("tool_performance_record_album_cover_loaded_time", "onActivityCreate");
        }
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        RecordAlbumView recordAlbumView = this.D;
        RemoteImageView remoteImageView = null;
        if (recordAlbumView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView = null;
        }
        View[] viewArr = new View[1];
        View view = recordAlbumView.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivUpload");
            view = null;
        }
        viewArr[0] = view;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(viewArr);
        RemoteImageView remoteImageView2 = this.y;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
        } else {
            remoteImageView = remoteImageView2;
        }
        listMutableListOf.add(remoteImageView);
        provider.invoke(listMutableListOf);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        C694510R5y c694510R5yLU;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        ViewGroup.LayoutParams layoutParams5;
        int i;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.LayoutParams layoutParams7;
        RelativeLayout.LayoutParams layoutParams8;
        RelativeLayout.LayoutParams layoutParams9;
        RelativeLayout.LayoutParams layoutParams10;
        RelativeLayout.LayoutParams layoutParams11;
        RelativeLayout.LayoutParams layoutParams12;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.wc_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.u = (TouchSensitiveRelativeLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.hjj);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.v = viewGroup;
        View viewRequireViewById3 = requireViewById(R.id.nqj);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.y = (RemoteImageView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._3ge_res_0x7f0abf5a);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById4;
        this.A = textView;
        PropReplaceService propReplaceService = PropReplaceService.INSTANCE;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
            textView = null;
        }
        propReplaceService.replace(textView);
        this.x = (TabHost) findViewById(R.id.yuj);
        View viewRequireViewById5 = requireViewById(R.id.vnp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        RecordAlbumView recordAlbumView = (RecordAlbumView) viewRequireViewById5;
        this.D = recordAlbumView;
        if (recordAlbumView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView = null;
        }
        ObjectContainer objectContainer = this.a;
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        recordAlbumView.LIZIZ(this, objectContainer, this, contextRequireSceneContext, activityRequireActivity, false, this.c, LLJJJIL(), new ALambdaS847S0100000_16(this, 1218));
        RecordAlbumView recordAlbumView2 = this.D;
        if (recordAlbumView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView2 = null;
        }
        recordAlbumView2.setUploadClickInterceptor(new ALambdaS847S0100000_16(this, 1220));
        C1473905j4.LIZIZ(LLJJJIL());
        RemoteImageView remoteImageView = this.y;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
            remoteImageView = null;
        }
        C0RJ2.LIZ(remoteImageView);
        ViewGroup viewGroupLLJJJIL = LLJJJIL();
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        C681580Qhd.LIZIZ(viewGroupLLJJJIL, C681580Qhd.LIZ(14.0f, contextRequireSceneContext2), 0, 0);
        RecordAlbumView recordAlbumView3 = this.D;
        if (recordAlbumView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView3 = null;
        }
        Context contextRequireSceneContext3 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext3, "requireSceneContext(...)");
        C681580Qhd.LIZIZ(recordAlbumView3, 0, 0, C681580Qhd.LIZ(14.0f, contextRequireSceneContext3));
        TextView textView2 = this.A;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
            textView2 = null;
        }
        Context contextRequireSceneContext4 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext4, "requireSceneContext(...)");
        C681580Qhd.LIZIZ(textView2, 0, C681580Qhd.LIZ(2.0f, contextRequireSceneContext4), 0);
        if (this.g != null) {
            this.w = (ViewGroup) requireViewById(R.id.fhs);
            this.z = (RemoteImageView) requireViewById(R.id.mud);
            this.B = (DuxTextView) requireViewById(R.id._129_res_0x7f0ab658);
            ViewGroup viewGroup2 = this.w;
            Intrinsics.checkNotNull(viewGroup2);
            viewGroup2.setVisibility(0);
            ViewGroup viewGroup3 = this.w;
            Intrinsics.checkNotNull(viewGroup3);
            Context contextRequireSceneContext5 = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext5, "requireSceneContext(...)");
            C681580Qhd.LIZIZ(viewGroup3, C681580Qhd.LIZ(14.0f, contextRequireSceneContext5), 0, 0);
            DuxTextView duxTextView = this.B;
            Intrinsics.checkNotNull(duxTextView);
            Context contextRequireSceneContext6 = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext6, "requireSceneContext(...)");
            C681580Qhd.LIZIZ(duxTextView, 0, C681580Qhd.LIZ(2.0f, contextRequireSceneContext6), 0);
            DuxTextView duxTextView2 = this.B;
            Intrinsics.checkNotNull(duxTextView2);
            duxTextView2.setTextSize(2, 13.0f);
            RemoteImageView remoteImageView2 = this.z;
            if (remoteImageView2 != null) {
                C0RJ2.LIZ(remoteImageView2);
            }
            C681810Qi0 c681810Qi0LIZ = this.g.LIZ(this.a, this);
            c681810Qi0LIZ.getClass();
            RemoteImageView remoteImageView3 = this.z;
            Intrinsics.checkNotNull(remoteImageView3);
            c681810Qi0LIZ.LIZ(remoteImageView3);
            DuxTextView duxTextView3 = this.B;
            Intrinsics.checkNotNull(duxTextView3);
            c681810Qi0LIZ.LJFF(duxTextView3);
            ViewGroup viewGroup4 = this.w;
            Intrinsics.checkNotNull(viewGroup4);
            c681810Qi0LIZ.LIZLLL(viewGroup4);
        }
        RemoteImageView remoteImageView4 = this.y;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
            remoteImageView4 = null;
        }
        ViewGroup.LayoutParams layoutParams13 = remoteImageView4.getLayoutParams();
        if (layoutParams13 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams13;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.addRule(13, -1);
        }
        TextView textView3 = this.A;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
            textView3 = null;
        }
        ViewGroup.LayoutParams layoutParams14 = textView3.getLayoutParams();
        if (layoutParams14 instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams14;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            layoutParams2.addRule(14, -1);
        }
        RemoteImageView remoteImageView5 = this.z;
        if (remoteImageView5 != null) {
            layoutParams3 = remoteImageView5.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams12 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
            layoutParams12.addRule(13, -1);
        }
        DuxTextView duxTextView4 = this.B;
        if (duxTextView4 != null) {
            layoutParams4 = duxTextView4.getLayoutParams();
        } else {
            layoutParams4 = null;
        }
        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams11 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
            layoutParams11.addRule(14, -1);
        }
        TextView textView4 = this.A;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
            textView4 = null;
        }
        textView4.setTextSize(2, 13.0f);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            if (RecordDockerBarFixFontScale.LIZ()) {
                ViewGroup.LayoutParams layoutParams15 = LLJJJIL().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams15, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) layoutParams15;
                layoutParams16.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams16.addRule(13);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJJJIL(), layoutParams16);
                ViewGroup viewGroup5 = this.w;
                if (viewGroup5 != null) {
                    layoutParams5 = viewGroup5.getLayoutParams();
                } else {
                    layoutParams5 = null;
                }
                if ((layoutParams5 instanceof RelativeLayout.LayoutParams) && (layoutParams10 = (RelativeLayout.LayoutParams) layoutParams5) != null) {
                    layoutParams10.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams10.addRule(13);
                    ViewGroup viewGroup6 = this.w;
                    if (viewGroup6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams10);
                    }
                }
                TouchSensitiveRelativeLayout touchSensitiveRelativeLayout = this.u;
                if (touchSensitiveRelativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordTool");
                    touchSensitiveRelativeLayout = null;
                }
                ViewGroup.LayoutParams layoutParams17 = touchSensitiveRelativeLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams17, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams18 = (FrameLayout.LayoutParams) layoutParams17;
                this.K = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (this.e.getValue().getFirst().booleanValue()) {
                    i = this.F + this.G;
                } else {
                    i = this.G;
                }
                layoutParams18.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams18.bottomMargin = i + this.K;
                TouchSensitiveRelativeLayout touchSensitiveRelativeLayout2 = this.u;
                if (touchSensitiveRelativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordTool");
                    touchSensitiveRelativeLayout2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(touchSensitiveRelativeLayout2, layoutParams18);
                RemoteImageView remoteImageView6 = this.y;
                if (remoteImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
                    remoteImageView6 = null;
                }
                ViewGroup.LayoutParams layoutParams19 = remoteImageView6.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams19, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams20 = (RelativeLayout.LayoutParams) layoutParams19;
                layoutParams20.addRule(13);
                Object tag = getView().getTag(R.id.n95);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(tag, bool)) {
                    int i2 = layoutParams20.width;
                    int i3 = layoutParams20.height;
                    float fViewZoomRatio = C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
                    layoutParams20.width = MathKt__MathJVMKt.roundToInt(i2 * fViewZoomRatio);
                    layoutParams20.height = MathKt__MathJVMKt.roundToInt(i3 * fViewZoomRatio);
                    getView().setTag(R.id.n95, bool);
                }
                RemoteImageView remoteImageView7 = this.y;
                if (remoteImageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEffect");
                    remoteImageView7 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView7, layoutParams20);
                RemoteImageView remoteImageView8 = this.z;
                if (remoteImageView8 != null) {
                    layoutParams6 = remoteImageView8.getLayoutParams();
                } else {
                    layoutParams6 = null;
                }
                if ((layoutParams6 instanceof RelativeLayout.LayoutParams) && (layoutParams9 = (RelativeLayout.LayoutParams) layoutParams6) != null) {
                    layoutParams9.addRule(13);
                    if (!Intrinsics.areEqual(getView().getTag(R.id.n92), bool)) {
                        int i4 = layoutParams9.width;
                        int i5 = layoutParams9.height;
                        float fViewZoomRatio2 = C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
                        layoutParams9.width = MathKt__MathJVMKt.roundToInt(i4 * fViewZoomRatio2);
                        layoutParams9.height = MathKt__MathJVMKt.roundToInt(i5 * fViewZoomRatio2);
                        getView().setTag(R.id.n92, bool);
                    }
                    RemoteImageView remoteImageView9 = this.z;
                    if (remoteImageView9 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView9, layoutParams9);
                    }
                }
                TextView textView5 = this.A;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
                    textView5 = null;
                }
                ViewGroup.LayoutParams layoutParams21 = textView5.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams21, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams22 = (RelativeLayout.LayoutParams) layoutParams21;
                layoutParams22.height = -2;
                layoutParams22.removeRule(12);
                layoutParams22.removeRule(13);
                layoutParams22.removeRule(15);
                layoutParams22.addRule(3, R.id.nqj);
                layoutParams22.addRule(14);
                TextView textView6 = this.A;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
                    textView6 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, layoutParams22);
                DuxTextView duxTextView5 = this.B;
                if (duxTextView5 != null) {
                    layoutParams7 = duxTextView5.getLayoutParams();
                } else {
                    layoutParams7 = null;
                }
                if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams8.height = -2;
                    layoutParams8.removeRule(12);
                    layoutParams8.removeRule(13);
                    layoutParams8.removeRule(15);
                    layoutParams8.addRule(3, R.id.mud);
                    layoutParams8.addRule(14);
                    DuxTextView duxTextView6 = this.B;
                    if (duxTextView6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView6, layoutParams8);
                    }
                }
            } else {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(LLJJJIL(), false);
            }
        }
        C690170QvU.LJ(this, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 1261));
        InterfaceC689590QuY interfaceC689590QuYLLJJIJIL = LLJJIJIL();
        if (interfaceC689590QuYLLJJIJIL != null && (c694510R5yR0 = interfaceC689590QuYLLJJIJIL.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 698));
        }
        InterfaceC687510QrC interfaceC687510QrCLLJJL = LLJJL();
        if (interfaceC687510QrCLLJJL != null && (c692300QyvD11 = interfaceC687510QrCLLJJL.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 699));
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity activity2 = (AppCompatActivity) activity;
        View view = getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        ObjectContainer diContainer = this.a;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Object objLJII = diContainer.LJII(null, ShortVideoContext.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.f13990t = new RecordStickerEntrancePresenter(activity2, this, (ShortVideoContext) objLJII, diContainer, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hjj), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqj), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqk), (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ge_res_0x7f0abf5a));
        this.e.observe(this, new AObjectS286S0100000_16(this, 700));
        this.b.observe(this, new AObjectS285S0100000_14(this, 1));
        this.f.LIZ.observe(this, new AObjectS286S0100000_16(this, 701));
        this.f.LIZIZ.observe(this, new AObjectS286S0100000_16(this, 702));
        this.d.observe(this, new AObjectS286S0100000_16(this, 703));
        C690170QvU.LJ(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 1262));
        C690170QvU.LJ(this, C0GU8.class, new ALambdaS900S0100000_16(this, 1263));
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.a.LJIILIIL(null, InterfaceC684500QmL.class);
        if (interfaceC684500QmL != null && (c694510R5yLU = interfaceC684500QmL.LU()) != null) {
            c694510R5yLU.observe(this, new AObjectS286S0100000_16(this, 704));
        }
        Creation creation = getShortVideoContext().U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getDisableRecordDockerTips(), Boolean.TRUE)) {
            C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 1219));
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C687690QrU.LIZIZ(R.layout.__res_0x7f0d4445, activityRequireActivity);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            View viewLIZ = ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d4445);
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4445, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.0QiU] */
    public RecordDockBarSceneV2(ObjectContainer diContainer, C692300Qyv<Integer> effectContainerVisibility, C692300Qyv<Integer> uploadVisibility, C694510R5y<Unit> needNoTouchListener, C689040Qtf<Pair<Boolean, Boolean>> relayoutEvent, C682150QiY paramsState, InterfaceC682210Qie interfaceC682210Qie) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(effectContainerVisibility, "effectContainerVisibility");
        Intrinsics.checkNotNullParameter(uploadVisibility, "uploadVisibility");
        Intrinsics.checkNotNullParameter(needNoTouchListener, "needNoTouchListener");
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        Intrinsics.checkNotNullParameter(paramsState, "paramsState");
        this.a = diContainer;
        this.b = effectContainerVisibility;
        this.c = uploadVisibility;
        this.d = needNoTouchListener;
        this.e = relayoutEvent;
        this.f = paramsState;
        this.g = interfaceC682210Qie;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.h = c694510R5y;
        this.i = c694510R5y;
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.l = new C680600Qg3(diContainer);
        this.f13989m = new C682160QiZ(diContainer);
        this.n = new C682170Qia(diContainer);
        this.o = C680170QfM.LIZIZ(diContainer, StoryBaseRecordBottomTabComponent.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.s = new C681420QhN(diContainer);
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(850));
        this.F = C2276541Dwv.LIZIZ();
        this.G = C2276541Dwv.LIZJ();
        this.H = C2276541Dwv.LIZ();
        this.I = C2268221DjV.LIZ().LJLIIIL().LIZJ(this);
        this.f13988J = new C0RDK() { // from class: X.0QiU
            @Override // X.C0RDH
            public final List<C0RDL> LJI() {
                ArrayList arrayList = new ArrayList();
                RecordAlbumView recordAlbumView = this.LJ.D;
                TextView textView = null;
                if (recordAlbumView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
                    recordAlbumView = null;
                }
                arrayList.add(recordAlbumView.getDefaultUpdateView());
                TextView textView2 = this.LJ.A;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvEffectDesc");
                } else {
                    textView = textView2;
                }
                arrayList.add(new C682120QiV(this.LJ.LLJJJIL(), textView));
                return arrayList;
            }
        };
    }
}
