package com.ss.android.ugc.aweme.material.ui;

import O.O;
import X.C01VX;
import X.C1119810f8a;
import X.C1324550kSo;
import X.C1325430kUE;
import X.C14HE;
import X.C1675980tbd;
import X.C20078413aV;
import X.C920003bv;
import X.InterfaceC20056613Sv;
import X.InterfaceC20091213cZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment;
import com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MaterialDetailItemFragment extends Fragment implements InterfaceC20091213cZ, SceneInterface {
    public static final /* synthetic */ int z = 0;
    public MaterialStruct c;
    public String d;
    public String e;
    public String f;
    public C20078413aV g;
    public DmtTextView h;
    public DmtTextView j;
    public DmtTextView k;
    public LineProgressBar l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f11192m;
    public ImageView n;
    public RemoteImageView o;
    public FrameLayout p;
    public DmtStatusView q;
    public DmtTextView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f11193t;
    public ImageView u;
    public boolean v;
    public boolean x;
    public final boolean w = true;
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 386));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/material/ui/MaterialDetailItemFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MaterialDetailItemFragment";
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        xV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        zV();
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        FrameLayout frameLayout = this.p;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            return null;
        }
        return frameLayout;
    }

    public final boolean vV() {
        return ToolUtils.isInstalledApp(getContext(), "com.lemon.lv");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C20078413aV c20078413aV = this.g;
        if (c20078413aV != null) {
            c20078413aV.stop();
        }
        C20078413aV c20078413aV2 = this.g;
        if (c20078413aV2 != null) {
            c20078413aV2.release();
        }
        this.v = false;
    }

    public final void uV() {
        ImageView imageView = this.n;
        final ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView = null;
        }
        imageView.bringToFront();
        ImageView imageView3 = this.n;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView3 = null;
        }
        if (imageView3.getVisibility() == 8) {
            return;
        }
        ImageView imageView4 = this.n;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setVisibility(0);
        imageView2.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0Ual
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                imageView2.setVisibility(8);
            }
        }).start();
    }

    public final void xV() {
        String strLJFF;
        C20078413aV c20078413aV = this.g;
        if (c20078413aV != null && ((C1324550kSo) c20078413aV.getPlayState()).isPlaying()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try pause ");
            MaterialStruct materialStruct = this.c;
            String strLJIIJJI = null;
            if (materialStruct != null) {
                strLJFF = materialStruct.LJFF();
            } else {
                strLJFF = null;
            }
            sb.append(strLJFF);
            sb.append(", ");
            MaterialStruct materialStruct2 = this.c;
            if (materialStruct2 != null) {
                strLJIIJJI = materialStruct2.LJIIJJI();
            }
            sb.append(strLJIIJJI);
            CrashlyticsWrapper.log(4, "MaterialDetailItemFragment", StringBuilderCache.release(sb));
            C20078413aV c20078413aV2 = this.g;
            if (c20078413aV2 != null) {
                c20078413aV2.pause();
            }
        }
    }

    public final void zV() {
        String strLJFF;
        if (!getUserVisibleHint()) {
            return;
        }
        C20078413aV c20078413aV = this.g;
        if (c20078413aV != null && ((C1324550kSo) c20078413aV.getPlayState()).isPaused()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try resume ");
            MaterialStruct materialStruct = this.c;
            String strLJIIJJI = null;
            if (materialStruct != null) {
                strLJFF = materialStruct.LJFF();
            } else {
                strLJFF = null;
            }
            sb.append(strLJFF);
            sb.append(", ");
            MaterialStruct materialStruct2 = this.c;
            if (materialStruct2 != null) {
                strLJIIJJI = materialStruct2.LJIIJJI();
            }
            sb.append(strLJIIJJI);
            CrashlyticsWrapper.log(4, "MaterialDetailItemFragment", StringBuilderCache.release(sb));
            C20078413aV c20078413aV2 = this.g;
            if (c20078413aV2 != null) {
                c20078413aV2.resume();
                return;
            }
            return;
        }
        wV();
    }

    public final void wV() {
        String strLJFF;
        MaterialStruct materialStruct;
        Video videoLJIILIIL;
        VideoUrlModel playAddr;
        String uri;
        MaterialStruct materialStruct2;
        Video videoLJIILIIL2;
        VideoUrlModel playAddr2;
        List<String> urlList;
        String strLJFF2;
        String strLJIIJJI;
        if (getUserVisibleHint()) {
            if (!this.x && !vV()) {
                return;
            }
            MaterialStruct materialStruct3 = this.c;
            LineProgressBar lineProgressBar = null;
            if (materialStruct3 == null || (strLJFF = materialStruct3.LJFF()) == null || (materialStruct = this.c) == null || (videoLJIILIIL = materialStruct.LJIILIIL()) == null || (playAddr = videoLJIILIIL.getPlayAddr()) == null || (uri = playAddr.getUri()) == null || (materialStruct2 = this.c) == null || (videoLJIILIIL2 = materialStruct2.LJIILIIL()) == null || (playAddr2 = videoLJIILIIL2.getPlayAddr()) == null || (urlList = playAddr2.getUrlList()) == null) {
                return;
            }
            C1325430kUE c1325430kUE = new C1325430kUE(strLJFF, CollectionsKt__CollectionsKt.mutableListOf(new C1119810f8a(strLJFF, uri, urlList)), "material_detail_item");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try play ");
            MaterialStruct materialStruct4 = this.c;
            if (materialStruct4 != null) {
                strLJFF2 = materialStruct4.LJFF();
            } else {
                strLJFF2 = null;
            }
            sb.append(strLJFF2);
            sb.append(", ");
            MaterialStruct materialStruct5 = this.c;
            if (materialStruct5 != null) {
                strLJIIJJI = materialStruct5.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            sb.append(strLJIIJJI);
            CrashlyticsWrapper.log(4, "MaterialDetailItemFragment", StringBuilderCache.release(sb));
            C20078413aV c20078413aV = this.g;
            if (c20078413aV != null) {
                c20078413aV.LIZ(c1325430kUE);
            }
            LineProgressBar lineProgressBar2 = this.l;
            if (lineProgressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
            } else {
                lineProgressBar = lineProgressBar2;
            }
            lineProgressBar.startAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initData() {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment.initData():void");
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z2) {
        super.setUserVisibleHint(z2);
        if (!this.v) {
            return;
        }
        if (z2) {
            zV();
            return;
        }
        RemoteImageView remoteImageView = this.o;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCover");
            remoteImageView = null;
        }
        remoteImageView.setVisibility(0);
        uV();
        xV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        MaterialStruct materialStruct;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            materialStruct = (MaterialStruct) arguments.getParcelable("material_detail_item");
        } else {
            materialStruct = null;
        }
        this.c = materialStruct;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("material_music_id");
        } else {
            string = null;
        }
        this.f = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("from_group_id");
        } else {
            string2 = null;
        }
        this.e = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string3 = arguments4.getString("enter_from");
        }
        this.d = string3;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
        interfaceC20056613SvLIZ.init(getContext(), new SimKitConfigImpl());
        interfaceC20056613SvLIZ.createSimKit().getClass();
        C20078413aV c20078413aV = new C20078413aV(new C1675980tbd());
        this.g = c20078413aV;
        c20078413aV.LIZLLL(this);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f116154);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3107));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = this.q;
        FrameLayout frameLayout = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView2 = this.q;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
        C20078413aV c20078413aV2 = this.g;
        if (c20078413aV2 != null) {
            c20078413aV2.LJIIIZ(new IPlayListener() { // from class: X.0kSn
                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                    IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                    IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z2) {
                    IPlayListener.CC.$default$onBuffering(this, str, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(boolean z2) {
                    IPlayListener.CC.$default$onBuffering(this, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str, boolean z2) {
                    IPlayListener.CC.$default$onCompleteLoaded(this, str, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z2) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, str, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    IPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str, int i) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str, i);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayPrepare(String str) {
                    IPlayListener.CC.$default$onPlayPrepare(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayRelease(String str) {
                    IPlayListener.CC.$default$onPlayRelease(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str) {
                    IPlayListener.CC.$default$onPlayStop(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                public final /* synthetic */ void onPreRenderReady(String str) {
                    OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPreparePlay(String str) {
                    IPlayListener.CC.$default$onPreparePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    IPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onResumePlay(String str) {
                    IPlayListener.CC.$default$onResumePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekEnd(String str, boolean z2) {
                    IPlayListener.CC.$default$onSeekEnd(this, str, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                    IPlayListener.CC.$default$onSeekStart(this, str, i, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayPause(String str) {
                    String strLJFF;
                    String strLJIIJJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("paused ");
                    MaterialStruct materialStruct = this.a.c;
                    ImageView imageView = null;
                    if (materialStruct != null) {
                        strLJFF = materialStruct.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    sb.append(strLJFF);
                    sb.append(", ");
                    MaterialStruct materialStruct2 = this.a.c;
                    if (materialStruct2 != null) {
                        strLJIIJJI = materialStruct2.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    sb.append(strLJIIJJI);
                    CrashlyticsWrapper.log(4, "MaterialDetailItemFragment", StringBuilderCache.release(sb));
                    if (this.a.getUserVisibleHint()) {
                        FragmentActivity activity = this.a.getActivity();
                        if (activity != null && activity.isFinishing()) {
                            return;
                        }
                        MaterialDetailItemFragment materialDetailItemFragment = this.a;
                        ImageView imageView2 = materialDetailItemFragment.n;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                            imageView2 = null;
                        }
                        imageView2.bringToFront();
                        ImageView imageView3 = materialDetailItemFragment.n;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                            imageView3 = null;
                        }
                        if (imageView3.getVisibility() == 0) {
                            return;
                        }
                        ImageView imageView4 = materialDetailItemFragment.n;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                        } else {
                            imageView = imageView4;
                        }
                        imageView.setVisibility(0);
                        imageView.setScaleX(2.5f);
                        imageView.setScaleY(2.5f);
                        imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                        imageView.setSelected(false);
                    }
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlaying(String str) {
                    String strLJFF;
                    String strLJIIJJI;
                    String strLJFF2;
                    User userLIZ;
                    String uid;
                    MaterialStruct materialStruct = this.a.c;
                    RemoteImageView remoteImageView = null;
                    if (materialStruct != null) {
                        strLJFF = materialStruct.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    MaterialStruct materialStruct2 = this.a.c;
                    if (materialStruct2 != null) {
                        strLJIIJJI = materialStruct2.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    CrashlyticsWrapper.log(4, "MaterialDetailItemFragment", O.C("playing ", strLJFF, ", ", strLJIIJJI));
                    this.a.uV();
                    RemoteImageView remoteImageView2 = this.a.o;
                    if (remoteImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageCover");
                    } else {
                        remoteImageView = remoteImageView2;
                    }
                    remoteImageView.setVisibility(8);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_install", this.a.vV() ? 1 : 0);
                    int i = 0;
                    eventMapBuilderNewBuilder.appendParam("video_type_id", 0);
                    MaterialStruct materialStruct3 = this.a.c;
                    String str2 = "";
                    if (materialStruct3 == null || (strLJFF2 = materialStruct3.LJFF()) == null) {
                        strLJFF2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("template_id", strLJFF2);
                    MaterialStruct materialStruct4 = this.a.c;
                    if (materialStruct4 != null && (userLIZ = materialStruct4.LIZ()) != null && (uid = userLIZ.getUid()) != null) {
                        str2 = uid;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str2);
                    MaterialStruct materialStruct5 = this.a.c;
                    if (materialStruct5 != null) {
                        i = materialStruct5.j;
                    }
                    eventMapBuilderNewBuilder.appendParam("in_search", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_template_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment", "com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment$initListeners$1", "onPlaying", "(Ljava/lang/String;)V", "0");
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayFailed(String str, MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                    MaterialDetailItemFragment materialDetailItemFragment = this.a;
                    RemoteImageView remoteImageView = materialDetailItemFragment.o;
                    DmtStatusView dmtStatusView3 = null;
                    if (remoteImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageCover");
                        remoteImageView = null;
                    }
                    remoteImageView.setVisibility(8);
                    LineProgressBar lineProgressBar = materialDetailItemFragment.l;
                    if (lineProgressBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
                        lineProgressBar = null;
                    }
                    lineProgressBar.stopAnimation();
                    DmtStatusView dmtStatusView4 = materialDetailItemFragment.q;
                    if (dmtStatusView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    } else {
                        dmtStatusView3 = dmtStatusView4;
                    }
                    dmtStatusView3.showError();
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    String uid;
                    String strLJFF;
                    String strLJFF2;
                    String str2;
                    Intent intent;
                    String stringExtra;
                    FragmentActivity activity;
                    Intent intent2;
                    User userLIZ;
                    String strLJFF3;
                    String strLJIIJJI;
                    MaterialDetailItemFragment materialDetailItemFragment = this.a;
                    RemoteImageView remoteImageView = materialDetailItemFragment.o;
                    if (remoteImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageCover");
                        remoteImageView = null;
                    }
                    remoteImageView.setVisibility(8);
                    ImageView imageView = materialDetailItemFragment.n;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                        imageView = null;
                    }
                    imageView.setVisibility(8);
                    LineProgressBar lineProgressBar = materialDetailItemFragment.l;
                    if (lineProgressBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
                        lineProgressBar = null;
                    }
                    lineProgressBar.stopAnimation();
                    if (!materialDetailItemFragment.getUserVisibleHint()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("try pause after first frame ");
                        MaterialStruct materialStruct = materialDetailItemFragment.c;
                        if (materialStruct != null) {
                            strLJFF3 = materialStruct.LJFF();
                        } else {
                            strLJFF3 = null;
                        }
                        sb.append(strLJFF3);
                        sb.append(", ");
                        MaterialStruct materialStruct2 = materialDetailItemFragment.c;
                        if (materialStruct2 != null) {
                            strLJIIJJI = materialStruct2.LJIIJJI();
                        } else {
                            strLJIIJJI = null;
                        }
                        sb.append(strLJIIJJI);
                        CrashlyticsWrapper.log(4, "MaterialDetailItemFragment", StringBuilderCache.release(sb));
                        materialDetailItemFragment.xV();
                    }
                    MaterialDetailItemFragment materialDetailItemFragment2 = this.a;
                    materialDetailItemFragment2.getClass();
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    FragmentActivity activity2 = materialDetailItemFragment2.getActivity();
                    if (activity2 != null) {
                        C1325320kU3.LIZIZ(C1325320kU3.LIZLLL(activity2), eventMapBuilder);
                    }
                    Pair[] pairArr = new Pair[9];
                    pairArr[0] = TuplesKt.to("music_id", materialDetailItemFragment2.f);
                    pairArr[1] = TuplesKt.to("group_id", materialDetailItemFragment2.e);
                    MaterialStruct materialStruct3 = materialDetailItemFragment2.c;
                    String str3 = "";
                    if (materialStruct3 == null || (userLIZ = materialStruct3.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
                        uid = "";
                    }
                    pairArr[2] = TuplesKt.to("author_id", uid);
                    MaterialStruct materialStruct4 = materialDetailItemFragment2.c;
                    if (materialStruct4 != null) {
                        strLJFF = materialStruct4.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    pairArr[3] = TuplesKt.to("template_id", strLJFF);
                    pairArr[4] = TuplesKt.to("template_type", "jianying");
                    MaterialStruct materialStruct5 = materialDetailItemFragment2.c;
                    if (materialStruct5 != null) {
                        strLJFF2 = materialStruct5.LJFF();
                    } else {
                        strLJFF2 = null;
                    }
                    pairArr[5] = TuplesKt.to("jianying_mv_id", strLJFF2);
                    if (materialDetailItemFragment2.vV()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    pairArr[6] = TuplesKt.to("is_videocut_ready", str2);
                    String stringExtra2 = materialDetailItemFragment2.d;
                    if (!StringUtilKt.isNotNullOrEmpty(stringExtra2)) {
                        stringExtra2 = null;
                    }
                    if (stringExtra2 == null && ((activity = materialDetailItemFragment2.getActivity()) == null || (intent2 = activity.getIntent()) == null || (stringExtra2 = intent2.getStringExtra("enter_from")) == null)) {
                        stringExtra2 = "";
                    }
                    pairArr[7] = TuplesKt.to("enter_from", stringExtra2);
                    FragmentActivity activity3 = materialDetailItemFragment2.getActivity();
                    if (activity3 != null && (intent = activity3.getIntent()) != null && (stringExtra = intent.getStringExtra("award")) != null) {
                        str3 = stringExtra;
                    }
                    pairArr[8] = TuplesKt.to("gold_amount", str3);
                    eventMapBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("template_play", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment", "com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment", "mobTemplatePlay", "()V", "0");
                }
            });
        }
        FrameLayout frameLayout2 = this.p;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
        } else {
            frameLayout = frameLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS65S0100000_28(this, 54));
        ((VideoCutDetailPageViewModel) this.y.getValue()).e.observe(this, new AObjectS165S0100000_28(this, 87));
        this.v = true;
        if (this.w) {
            wV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Video videoLJIILIIL;
        Video videoLJIILIIL2;
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d106c, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._450_res_0x7f0ac9b5);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d109a);
        try {
            Result.m1866constructorimpl(viewStub.inflate());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.mat29", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1qa_res_0x7f0ab453);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = dmtTextView;
        FrameLayout frameLayout = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("materialAuthorName");
            dmtTextView = null;
        }
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("materialAuthorName");
            dmtTextView2 = null;
        }
        dmtTextView.setTypeface(dmtTextView2.getTypeface(), 1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3id_res_0x7f0abfaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ot2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (LineProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oc_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f11192m = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jr__res_0x7f0a42ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.o = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gjw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.p = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.q = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h_j_res_0x7f0a3905);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ut_res_0x7f0abb52);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3jo_res_0x7f0abfe0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.r = dmtTextView3;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoCutComplianceInfo");
            dmtTextView3 = null;
        }
        int i2 = 8;
        if (vV()) {
            i = 8;
        } else {
            i = 0;
        }
        dmtTextView3.setVisibility(i);
        ImageView imageView = this.n;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView = null;
        }
        if (!this.w) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        this.f11193t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mlg);
        this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0x6_res_0x7f0aaf44);
        int i3 = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ || (getActivity() instanceof MaterialDetailActivity)) {
            ViewGroup viewGroup2 = this.f11192m;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoLayout");
                viewGroup2 = null;
            }
            ViewGroup viewGroup3 = this.f11192m;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoLayout");
                viewGroup3 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup3.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = 0;
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
            LineProgressBar lineProgressBar = this.l;
            if (lineProgressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
                lineProgressBar = null;
            }
            LineProgressBar lineProgressBar2 = this.l;
            if (lineProgressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
                lineProgressBar2 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = lineProgressBar2.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                marginLayoutParams2 = null;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = 0;
            } else {
                marginLayoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lineProgressBar, marginLayoutParams2);
        }
        initData();
        MaterialStruct materialStruct = this.c;
        if (materialStruct != null && (videoLJIILIIL = materialStruct.LJIILIIL()) != null) {
            int width = videoLJIILIIL.getWidth();
            MaterialStruct materialStruct2 = this.c;
            if (materialStruct2 != null && (videoLJIILIIL2 = materialStruct2.LJIILIIL()) != null) {
                int height = videoLJIILIIL2.getHeight();
                FrameLayout frameLayout2 = this.p;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                    frameLayout2 = null;
                }
                ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
                if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
                    layoutParams = (ConstraintLayout.LayoutParams) layoutParams4;
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    layoutParams.dimensionRatio = String.valueOf(width / height);
                    FrameLayout frameLayout3 = this.p;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                    } else {
                        frameLayout = frameLayout3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                }
            }
        }
        this.x = vV();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
