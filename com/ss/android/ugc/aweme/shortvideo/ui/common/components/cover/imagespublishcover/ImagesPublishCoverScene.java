package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import X.C0TI1;
import X.C0TJN;
import X.C0TJO;
import X.C0U3P;
import X.C1386500m4j;
import X.C2268221DjV;
import X.C759890Tke;
import X.C759970Tkm;
import X.InterfaceC766370Tv6;
import X.InterfaceC770280U3j;
import X.InterfaceC770290U3k;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.property.EnableImageAlbumReeditEdit;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishThumbnailContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagesThumbnailRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ImagesPublishCoverScene extends UIScene<C0U3P, C759890Tke> {
    public static final /* synthetic */ int c = 0;
    public ViewGroup a;
    public StableFloatChild b;

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        StableFloatChild stableFloatChild = this.b;
        if (stableFloatChild != null) {
            getUiStates().getState().LIZ.LIZIZ(stableFloatChild);
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup viewGroup = this.a;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
            viewGroup = null;
        }
        if (viewGroup instanceof ImagePublishThumbnailContainer) {
            ViewGroup viewGroup3 = this.a;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
                viewGroup3 = null;
            }
            final ImagePublishThumbnailContainer imagePublishThumbnailContainer = (ImagePublishThumbnailContainer) viewGroup3;
            Context context = imagePublishThumbnailContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imagePublishThumbnailContainer.setThumbnailItemSize(C759970Tkm.LIZ(context));
            imagePublishThumbnailContainer.setSkipEdit(getUiActions().LJIIIIZZ.invoke().booleanValue());
            imagePublishThumbnailContainer.setDisableAddImages(Boolean.valueOf(getUiStates().getState().LIZIZ));
            imagePublishThumbnailContainer.LIZIZ();
            imagePublishThumbnailContainer.setCanShowThumbGuidePopupWindow(false);
            imagePublishThumbnailContainer.setCanRemoveAllImages(false);
            imagePublishThumbnailContainer.setMinItemCount(getUiStates().getState().LJI);
            if (getUiActions().LJIIIIZZ.invoke().booleanValue()) {
                UIUtils uIUtils = UIUtils.INSTANCE;
                Context context2 = imagePublishThumbnailContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LayoutParamExtensionsKt.LJII(uIUtils.dp2px(context2, 18.0d), imagePublishThumbnailContainer);
            }
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$setConfigs$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0U3P) obj).LIZLLL);
                }
            }, null, new ALambdaS491S0200000_18(this, imagePublishThumbnailContainer, 63), 2, null);
            if (!getUiStates().getState().LJ) {
                imagePublishThumbnailContainer.setOnViewHolderEventListener(new InterfaceC766370Tv6() { // from class: X.0U3S
                    @Override // X.InterfaceC766370Tv6
                    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if (holder instanceof C0U3T) {
                            if (i == 0) {
                                C0U3T c0u3t = (C0U3T) holder;
                                c0u3t.a.setVisibility(8);
                                if (EnableImageAlbumReeditEdit.LIZ()) {
                                    c0u3t.c.setVisibility(0);
                                    return;
                                } else {
                                    c0u3t.b.setVisibility(0);
                                    return;
                                }
                            }
                            C0U3T c0u3t2 = (C0U3T) holder;
                            if (EnableImageAlbumReeditEdit.LIZ()) {
                                c0u3t2.c.setVisibility(8);
                            } else {
                                c0u3t2.b.setVisibility(8);
                            }
                        }
                    }
                });
            }
            if (getUiStates().getState().LJ) {
                imagePublishThumbnailContainer.setOnCoverChooseListener(new ACListenerS40S0100000_2(this, 3966));
                imagePublishThumbnailContainer.setOnCoverUpdateListener(new C0TI1() { // from class: X.0U3U
                });
            }
            if (!getUiStates().getState().LIZIZ) {
                imagePublishThumbnailContainer.setOnAddImageListener(new ACListenerS40S0100000_2(this, 3967));
            }
            if (!getUiStates().getState().LIZJ) {
                imagePublishThumbnailContainer.setOnImageItemDeletedListener(new InterfaceC770290U3k() { // from class: X.0Tkz
                    @Override // X.InterfaceC770290U3k
                    public final void LIZ(int i) {
                        this.LIZ.getUiActions().LIZLLL.invoke(Integer.valueOf(i));
                    }

                    @Override // X.InterfaceC770290U3k
                    public final boolean LIZIZ(int i) {
                        return this.LIZ.getUiActions().LJ.invoke(Integer.valueOf(i)).booleanValue();
                    }
                });
            }
            imagePublishThumbnailContainer.setOnDragStartListener(new InterfaceC770280U3j() { // from class: X.0U3R
                @Override // X.InterfaceC770280U3j
                public final void LIZ(int i) {
                    this.LIZ.getUiActions().LIZ.invoke(Integer.valueOf(i));
                }
            });
            imagePublishThumbnailContainer.setOnItemSwapListener(new C0TJO() { // from class: X.0Tl4
                @Override // X.C0TJO
                public final void LIZ(int i, int i2) {
                    this.LIZ.getUiActions().LIZIZ.invoke(Boolean.TRUE, Integer.valueOf(i), Integer.valueOf(i2));
                }

                @Override // X.C0TJO
                public final void LIZIZ(int i, int i2) {
                    this.LIZ.getUiActions().LIZIZ.invoke(Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2));
                }
            });
            imagePublishThumbnailContainer.setOnItemClickListener(new C0TJN() { // from class: X.0Tl2
                @Override // X.C0TJN
                public final void LIZ(SimpleDraweeView view, int i) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.LIZ.getUiActions().LJFF.invoke(Integer.valueOf(i), Boolean.TRUE);
                }
            });
            ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = imagePublishThumbnailContainer.i;
            if (imagesThumbnailRecyclerView != null) {
                imagesThumbnailRecyclerView.setItemAnimator(null);
            }
            TimonTransmit.android_view_View_post(imagePublishThumbnailContainer, new Runnable(this) { // from class: X.0Tl6
                public CallbackRunnable _d_p;
                public final /* synthetic */ ImagesPublishCoverScene b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imagePublishThumbnailContainer, iArr);
                    Activity activity = this.b.getActivity();
                    if (activity != null) {
                        iArr[1] = iArr[1] - C706770RhA.LJIILIIL(activity);
                    }
                    imagePublishThumbnailContainer.setLocation(iArr);
                }
            });
        } else {
            ViewGroup viewGroup4 = this.a;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
                viewGroup4 = null;
            }
            if (viewGroup4 instanceof ImagePublishBigCoverContainer) {
                ViewGroup viewGroup5 = this.a;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
                    viewGroup5 = null;
                }
                ImagePublishBigCoverContainer imagePublishBigCoverContainer = (ImagePublishBigCoverContainer) viewGroup5;
                imagePublishBigCoverContainer.setMinItemCount(getUiStates().getState().LJI);
                imagePublishBigCoverContainer.setDisableAddImages(getUiStates().getState().LIZIZ);
                imagePublishBigCoverContainer.setDisableDeleteImages(getUiStates().getState().LIZJ);
                imagePublishBigCoverContainer.setEnableEditCover(getUiStates().getState().LJFF);
                UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$setConfigs$4
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C0U3P) obj).LIZLLL);
                    }
                }, null, new ALambdaS491S0200000_18(this, imagePublishBigCoverContainer, 64), 2, null);
                if (getUiStates().getState().LJ) {
                    imagePublishBigCoverContainer.setOnCoverChooseListener(new ACListenerS40S0100000_2(this, 3968));
                    imagePublishBigCoverContainer.setOnCoverUpdateListener(new C0TI1() { // from class: X.0U3V
                    });
                }
                if (!getUiStates().getState().LIZIZ) {
                    imagePublishBigCoverContainer.setOnAddImageListener(new ACListenerS40S0100000_2(this, 3965));
                }
                if (!getUiStates().getState().LIZJ) {
                    imagePublishBigCoverContainer.setOnItemDeletedListener(new InterfaceC770290U3k() { // from class: X.0Tky
                        @Override // X.InterfaceC770290U3k
                        public final void LIZ(int i) {
                            this.LIZ.getUiActions().LIZLLL.invoke(Integer.valueOf(i));
                        }

                        @Override // X.InterfaceC770290U3k
                        public final boolean LIZIZ(int i) {
                            return this.LIZ.getUiActions().LJ.invoke(Integer.valueOf(i)).booleanValue();
                        }
                    });
                }
                imagePublishBigCoverContainer.setOnDragStartListener(new InterfaceC770280U3j() { // from class: X.0U3Q
                    @Override // X.InterfaceC770280U3j
                    public final void LIZ(int i) {
                        this.LIZ.getUiActions().LIZ.invoke(Integer.valueOf(i));
                    }
                });
                imagePublishBigCoverContainer.setOnItemSwapListener(new C0TJO() { // from class: X.0Tl3
                    @Override // X.C0TJO
                    public final void LIZ(int i, int i2) {
                        this.LIZ.getUiActions().LIZIZ.invoke(Boolean.TRUE, Integer.valueOf(i), Integer.valueOf(i2));
                    }

                    @Override // X.C0TJO
                    public final void LIZIZ(int i, int i2) {
                        this.LIZ.getUiActions().LIZIZ.invoke(Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2));
                    }
                });
                imagePublishBigCoverContainer.setOnItemClickListener(new ALambdaS955S0100000_18(this, 12));
                imagePublishBigCoverContainer.setOnSlideListener(getUiActions().LJIIIZ);
                RecyclerView recyclerView = imagePublishBigCoverContainer.h;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
                    recyclerView = null;
                }
                recyclerView.setItemAnimator(null);
            }
        }
        ViewGroup viewGroup6 = this.a;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
            viewGroup6 = null;
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.skz);
        ViewGroup viewGroup7 = this.a;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
            viewGroup7 = null;
        }
        if (viewGroup7 instanceof ImagePublishThumbnailContainer) {
            C2268221DjV.LIZ().getUiService().getClass();
            if (TiktokSkinHelper.isNightMode()) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0806f0);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0806ef);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into(smartImageView);
                lightenImageRequestBuilderLoad2.display();
            }
        }
        if (getUiStates().getState().LIZIZ) {
            smartImageView.setVisibility(8);
        } else {
            smartImageView.setVisibility(0);
            Intrinsics.checkNotNull(smartImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(smartImageView, this, 1079));
        }
        ViewGroup viewGroup8 = this.a;
        if (viewGroup8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
            viewGroup8 = null;
        }
        if (viewGroup8 instanceof ImagePublishThumbnailContainer) {
            ViewGroup viewGroup9 = this.a;
            if (viewGroup9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
            } else {
                viewGroup2 = viewGroup9;
            }
            ImagePublishThumbnailContainer imagePublishThumbnailContainer2 = (ImagePublishThumbnailContainer) viewGroup2;
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0U3P) obj).LJIIIIZZ;
                }
            }, null, new ALambdaS902S0100000_18(imagePublishThumbnailContainer2, 218), 2, null);
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0U3P) obj).LJIIIZ;
                }
            }, null, new ALambdaS902S0100000_18(imagePublishThumbnailContainer2, 219), 2, null);
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$1$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0U3P) obj).LJIIJ;
                }
            }, null, new ALambdaS902S0100000_18(imagePublishThumbnailContainer2, 220), 2, null);
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$1$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0U3P) obj).LJIIJJI;
                }
            }, null, new ALambdaS902S0100000_18(imagePublishThumbnailContainer2, 221), 2, null);
            return;
        }
        ViewGroup viewGroup10 = this.a;
        if (viewGroup10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
            viewGroup10 = null;
        }
        if (!(viewGroup10 instanceof ImagePublishBigCoverContainer)) {
            return;
        }
        ViewGroup viewGroup11 = this.a;
        if (viewGroup11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbnailContainer");
        } else {
            viewGroup2 = viewGroup11;
        }
        ImagePublishBigCoverContainer imagePublishBigCoverContainer2 = (ImagePublishBigCoverContainer) viewGroup2;
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U3P) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS902S0100000_18(imagePublishBigCoverContainer2, 222), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$2$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U3P) obj).LJIIIZ;
            }
        }, null, new ALambdaS902S0100000_18(imagePublishBigCoverContainer2, 223), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$2$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U3P) obj).LJIIJ;
            }
        }, null, new ALambdaS902S0100000_18(imagePublishBigCoverContainer2, 224), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene$initEvents$2$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U3P) obj).LJIIJJI;
            }
        }, null, new ALambdaS902S0100000_18(imagePublishBigCoverContainer2, 225), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._0h3_res_0x7f0aacab);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (ViewGroup) viewRequireViewById;
        if (!getUiStates().getState().LJII) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = C759970Tkm.LIZ(context);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (getUiStates().getState().LJII) {
            if (C1386500m4j.LIZ(R.layout.__res_0x7f0d2e6f, "ImagesPublishCoverComponent")) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                View viewLIZIZ = C1386500m4j.LIZIZ(R.layout.__res_0x7f0d2e6f, activityRequireActivity, "ImagesPublishCoverComponent", new ALambdaS97S0201000_1(R.layout.__res_0x7f0d2e6f, inflater, container, 3));
                Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewLIZIZ;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e6f, container, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e70, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
