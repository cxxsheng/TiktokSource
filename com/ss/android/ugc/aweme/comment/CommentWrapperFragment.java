package com.ss.android.ugc.aweme.comment;

import X.C08F6;
import X.C092D;
import X.C093I;
import X.C093L;
import X.C09DR;
import X.C1050820dLJ;
import X.C1051100dLl;
import X.C1052170dNU;
import X.C1686330tsK;
import X.C1694610u5g;
import X.C1695730u7U;
import X.C1DW1;
import X.C1DW4;
import X.C2037507rm;
import X.C23493092i;
import X.C2378709Dq;
import X.C2379609Dz;
import X.C300640Bjf;
import X.C508350Jpu;
import X.C863940Xo5;
import X.InterfaceC1041800d6l;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1056080dTn;
import X.InterfaceC1057810dWa;
import X.InterfaceC1068780doH;
import Y.AObjectS162S0100000_24;
import Y.AObserverS254S0100000_24;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.RVCommentDialogHeightOpt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.comment.CommentWrapperFragment;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.PadLongVideoPlayPageType;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.vm.PageControlViewModel;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class CommentWrapperFragment extends AmeBaseFragment implements InterfaceC1068780doH {
    public InterfaceC1057810dWa d;
    public VideoCommentPageParam e;
    public boolean f;
    public RelatedVideoViewModel g;
    public PageControlViewModel j;
    public int n;
    public final C09DR c = null;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 205));
    public final AObjectS162S0100000_24 k = new AObjectS162S0100000_24(this, 40);
    public final AObjectS162S0100000_24 l = new AObjectS162S0100000_24(this, 41);

    /* renamed from: m, reason: collision with root package name */
    public final boolean f8948m = true;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/CommentWrapperFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentWrapperFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean vV() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.vm.RelatedVideoViewModel r0 = r5.g
            r4 = 0
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0tsK> r0 = r0.d
            if (r0 == 0) goto L41
            java.lang.Object r3 = r0.getValue()
            X.0tsK r3 = (X.C1686330tsK) r3
            if (r3 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r3.a
            java.lang.String r1 = r3.e
        L15:
            java.lang.String r0 = "video_title"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L29
            if (r3 == 0) goto L3f
            java.lang.String r1 = r3.e
        L21:
            java.lang.String r0 = "bottom_bar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L45
        L29:
            java.lang.String r0 = "medium_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L45
            if (r2 == 0) goto L39
            boolean r0 = r2.isCopyRightLongVideo()
            if (r0 != 0) goto L45
        L39:
            boolean r0 = r5.f
            if (r0 != 0) goto L45
            r0 = 1
            return r0
        L3f:
            r1 = r4
            goto L21
        L41:
            r3 = r4
        L42:
            r2 = r4
            r1 = r4
            goto L15
        L45:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.CommentWrapperFragment.vV():boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C863940Xo5 event) {
        String str;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C1686330tsK value = C092D.LIZIZ(activity).d.getValue();
        if (value == null || (str = value.d) == null) {
            str = "";
        }
        DownloadXiGuaHelper downloadXiGuaHelper = new DownloadXiGuaHelper(activity, str);
        C1686330tsK value2 = C092D.LIZIZ(activity).d.getValue();
        if (value2 != null && (aweme = value2.a) != null) {
            downloadXiGuaHelper.LJFF(event.LIZJ, aweme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uV(Fragment fragment) {
        InterfaceC1056080dTn interfaceC1056080dTn;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = getActivity();
        ViewGroup viewGroup = null;
        if (activity != null) {
            viewGroup = (ViewGroup) activity.findViewById(R.id.saj);
        }
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            CommentService.LIZ.getClass();
            InterfaceC1041800d6l interfaceC1041800d6l = (InterfaceC1041800d6l) CommentServiceImpl.LLLL().LLLILZJ(InterfaceC1041800d6l.class, fragment);
            if (interfaceC1041800d6l != null) {
                interfaceC1041800d6l.S5(viewGroup);
                return;
            }
            return;
        }
        if (!(fragment instanceof InterfaceC1056080dTn) || (interfaceC1056080dTn = (InterfaceC1056080dTn) fragment) == null) {
            return;
        }
        interfaceC1056080dTn.S5(viewGroup);
    }

    public final void wV(Integer num) {
        if (num != null) {
            this.n = num.intValue();
        }
        if (this.f8948m) {
            View view = getView();
            if (view != null) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.n);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), 0);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        NextLiveData<Boolean> nextLiveData;
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onActivityCreated(bundle);
        EventBusWrapper.register(this);
        C093L.LIZ(this);
        wV(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        View view = getView();
        if (view != null && (rootView = view.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b4__res_0x7f0a11da)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0doE
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    CommentWrapperFragment commentWrapperFragment = this.a;
                    int i9 = i4 - i2;
                    if (commentWrapperFragment.n != i9) {
                        commentWrapperFragment.wV(Integer.valueOf(i9));
                    }
                }
            });
        }
        RelatedVideoViewModel relatedVideoViewModel = this.g;
        if (relatedVideoViewModel != null && (nextLiveData = relatedVideoViewModel.l) != null) {
            nextLiveData.observe(this, new C508350Jpu(new ALambdaS908S0100000_24(this, 135)));
        }
        if (vV()) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C092D.LIZIZ(activity).d.observe(this, new C508350Jpu(new ALambdaS908S0100000_24(this, 136)));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C092D.LIZIZ(activity2).c.observe(this, new AObserverS254S0100000_24(this, 2));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        String relatedVideoClickEnterMethod;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        NextLiveData<C1686330tsK> nextLiveData;
        NextLiveData<C1686330tsK> nextLiveData2;
        NextLiveData<C1686330tsK> nextLiveData3;
        C1686330tsK value;
        super.setUserVisibleHint(z);
        if (z) {
            if (vV()) {
                RelatedVideoViewModel relatedVideoViewModel = this.g;
                if (relatedVideoViewModel != null && (nextLiveData3 = relatedVideoViewModel.d) != null && (value = nextLiveData3.getValue()) != null) {
                    xV(value);
                }
                RelatedVideoViewModel relatedVideoViewModel2 = this.g;
                if (relatedVideoViewModel2 != null && (nextLiveData2 = relatedVideoViewModel2.d) != null) {
                    nextLiveData2.removeObserver(this.k);
                }
                RelatedVideoViewModel relatedVideoViewModel3 = this.g;
                if (relatedVideoViewModel3 != null && (nextLiveData = relatedVideoViewModel3.d) != null) {
                    nextLiveData.observe(this, this.k);
                }
                RelatedVideoViewModel relatedVideoViewModel4 = this.g;
                if (relatedVideoViewModel4 != null && (qLiveData2 = relatedVideoViewModel4.c) != null) {
                    qLiveData2.removeObserver(this.l);
                }
                RelatedVideoViewModel relatedVideoViewModel5 = this.g;
                if (relatedVideoViewModel5 != null && (qLiveData = relatedVideoViewModel5.c) != null) {
                    qLiveData.observe(this, this.l);
                }
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                String str = C092D.LIZIZ(activity).f;
                VideoCommentPageParam videoCommentPageParam = this.e;
                if (videoCommentPageParam != null) {
                    relatedVideoClickEnterMethod = videoCommentPageParam.getRelatedVideoClickEnterMethod();
                } else {
                    relatedVideoClickEnterMethod = null;
                }
                if (!Intrinsics.areEqual(relatedVideoClickEnterMethod, str)) {
                    VideoCommentPageParam videoCommentPageParam2 = this.e;
                    if (videoCommentPageParam2 != null) {
                        videoCommentPageParam2.setRelatedVideoClickEnterMethod(str);
                    }
                    InterfaceC1057810dWa interfaceC1057810dWa = this.d;
                    if (interfaceC1057810dWa != null) {
                        interfaceC1057810dWa.onPageParamChange(this.e, false);
                    }
                }
            }
            InterfaceC1057810dWa interfaceC1057810dWa2 = this.d;
            if (interfaceC1057810dWa2 != null) {
                interfaceC1057810dWa2.onCommentPageShow(getActivity(), null);
                return;
            }
            return;
        }
        InterfaceC1057810dWa interfaceC1057810dWa3 = this.d;
        if (interfaceC1057810dWa3 == null) {
            return;
        }
        interfaceC1057810dWa3.onCommentPageDismiss(getActivity(), "other_type");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onCommentPublishSuccess(C1051100dLl event) {
        Object[] objArr;
        String str;
        C093I c093i;
        MutableLiveData mutableLiveData;
        QLiveData<Boolean> qLiveData;
        MutableLiveData mutableLiveData2;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Object obj = event.LIZIZ;
            String groupId = null;
            if ((obj instanceof Object[]) && (obj instanceof Object[]) && (objArr = (Object[]) obj) != null && objArr.length == 2) {
                Object obj2 = objArr[0];
                if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                    Object obj3 = objArr[1];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.Comment");
                    Comment comment = (Comment) obj3;
                    VideoCommentPageParam videoCommentPageParam = this.e;
                    if (videoCommentPageParam != null) {
                        groupId = videoCommentPageParam.getGroupId();
                    }
                    if (Intrinsics.areEqual(str, groupId) && event.LIZ == 3) {
                        String replyId = comment.getReplyId();
                        if (replyId == null || replyId.length() == 0 || Intrinsics.areEqual(comment.getReplyId(), "0")) {
                            C1DW4 c1dw4 = C1DW4.LIZIZ;
                            if (c1dw4.LIZJ() == PadLongVideoPlayPageType.PAD_LONG_VIDEO_META_COMMENT_RIGHT && IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
                                PageControlViewModel pageControlViewModel = this.j;
                                if (pageControlViewModel != null && (qLiveData3 = pageControlViewModel.b) != null) {
                                    qLiveData3.postValue(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                            if (c1dw4.LIZJ() == PadLongVideoPlayPageType.PAD_LONG_VIDEO_RELATED_RIGHT && IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
                                PageControlViewModel pageControlViewModel2 = this.j;
                                if (pageControlViewModel2 != null && (qLiveData2 = pageControlViewModel2.b) != null) {
                                    qLiveData2.postValue(Boolean.TRUE);
                                }
                                PageControlViewModel pageControlViewModel3 = this.j;
                                if (pageControlViewModel3 != null && (mutableLiveData2 = (MutableLiveData) pageControlViewModel3.e.getValue()) != null) {
                                    mutableLiveData2.postValue(0);
                                }
                                PageControlViewModel pageControlViewModel4 = this.j;
                                if (pageControlViewModel4 != null && (qLiveData = pageControlViewModel4.a) != null) {
                                    qLiveData.postValue(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                            FragmentActivity fragmentActivityRequireActivity = requireActivity();
                            if (fragmentActivityRequireActivity == null) {
                                c093i = new C093I();
                            } else {
                                c093i = (C093I) ViewModelProviders.of(fragmentActivityRequireActivity).get(C093I.class);
                            }
                            Boolean value = c093i.b.getValue();
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(value, bool)) {
                                c093i.c.setValue(bool);
                            }
                            PageControlViewModel pageControlViewModel5 = this.j;
                            if (pageControlViewModel5 != null && (mutableLiveData = (MutableLiveData) pageControlViewModel5.e.getValue()) != null) {
                                mutableLiveData.postValue(1);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com199", "ocom1pubsu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0dWa] */
    /* JADX WARN: Type inference failed for: r14v0, types: [androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.comment.CommentWrapperFragment] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.fragment.app.Fragment] */
    public final void xV(C1686330tsK c1686330tsK) {
        VideoCommentPageParam videoCommentPageParam;
        View viewFindViewById;
        ?? r0;
        View view;
        VideoCommentPageParam videoCommentPageParam2;
        String aid;
        View viewLIZIZ;
        String aid2;
        boolean z;
        Long lValueOf;
        int screenHeight;
        Aweme aweme = c1686330tsK.a;
        if (aweme == null || aweme.getAid() == null) {
            return;
        }
        boolean zIsAwemeFromXiGua = aweme.isAwemeFromXiGua();
        FragmentActivity activity = getActivity();
        InterfaceC1052840dOZ interfaceC1052840dOZ = (InterfaceC1052840dOZ) this.h.getValue();
        Aweme aweme2 = c1686330tsK.a;
        if (aweme2 != null && aweme2.getAid() != null) {
            boolean zIsAwemeFromXiGua2 = aweme2.isAwemeFromXiGua();
            CommentListPanelConfig.Companion.getClass();
            C1052170dNU c1052170dNU = new C1052170dNU();
            c1052170dNU.LJII = false;
            boolean z2 = !zIsAwemeFromXiGua2;
            c1052170dNU.LJ = z2;
            c1052170dNU.LIZLLL = z2;
            c1052170dNU.LJIIIIZZ = true;
            CommentListPanelConfig commentListPanelConfigLIZ = c1052170dNU.LIZ();
            String str = c1686330tsK.d;
            Pair[] pairArr = new Pair[15];
            pairArr[0] = TuplesKt.to("album_id", C1695730u7U.LJIIZILJ(aweme2));
            pairArr[1] = TuplesKt.to("episode_id", C1695730u7U.LJIJJLI(aweme2));
            pairArr[2] = TuplesKt.to("episode_type", String.valueOf(C1695730u7U.LJJ(aweme2)));
            pairArr[3] = TuplesKt.to("group_source", String.valueOf(C1695730u7U.LJJIFFI(aweme2)));
            String str2 = c1686330tsK.e;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            pairArr[4] = TuplesKt.to("ancestor_enter_method", str2);
            pairArr[5] = TuplesKt.to("ancestor_group_id", c1686330tsK.h);
            pairArr[6] = TuplesKt.to("group_id", C1695730u7U.LJJI(aweme2));
            String str4 = aweme2.libfinsertTaskId;
            if (str4 == null) {
                str4 = "";
            }
            pairArr[7] = TuplesKt.to("insert_task_id", str4);
            String str5 = aweme2.boostHistoryId;
            if (str5 == null) {
                str5 = "";
            }
            pairArr[8] = TuplesKt.to("boost_task_id", str5);
            String authorUid = aweme2.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            pairArr[9] = TuplesKt.to("author_id", authorUid);
            pairArr[10] = TuplesKt.to("recommend_type", C2378709Dq.LIZ(aweme2));
            Aweme aweme3 = c1686330tsK.a;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            pairArr[11] = TuplesKt.to("log_pb", C23493092i.LIZ(activity, aid));
            pairArr[12] = TuplesKt.to("is_related_video_page", 1);
            pairArr[13] = TuplesKt.to("is_fullscreen", 0);
            pairArr[14] = TuplesKt.to("previous_page", c1686330tsK.c);
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (activity != null) {
                viewLIZIZ = C300640Bjf.LIZIZ(activity);
            } else {
                viewLIZIZ = null;
            }
            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<this>");
            if (viewLIZIZ != null) {
                for (Map.Entry<String, String> entry : C08F6.LIZ(viewLIZIZ.getContext()).Yk1(viewLIZIZ).entrySet()) {
                    String value = entry.getValue();
                    if (value != null) {
                        if (mapMutableMapOf instanceof HashMap) {
                            ((HashMap) mapMutableMapOf).put(entry.getKey(), value);
                        } else if (TypeIntrinsics.isMutableMap(mapMutableMapOf)) {
                            mapMutableMapOf.put(entry.getKey(), value);
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(c1686330tsK.e, "homepage_mediumvideo")) {
                mapMutableMapOf.putAll(MLVideoCommonMobExtentionsKt.LJFF(aweme2, "homepage_mediumvideo_detail"));
            }
            mapMutableMapOf.putAll(C2379609Dz.LJ(aweme2));
            mapMutableMapOf.putAll(C1694610u5g.LIZIZ.LJIILL(aweme2));
            String aid3 = aweme2.getAid();
            if (aid3 != null) {
                str3 = aid3;
            }
            videoCommentPageParam = new VideoCommentPageParam(str3, str, 0, CommentListScene.RELATED_VIDEO);
            videoCommentPageParam.setSlidesDetail(false);
            videoCommentPageParam.setEnterFrom(str);
            videoCommentPageParam.setEventType("related_video_page");
            videoCommentPageParam.setAuthorUid(aweme2.getAuthorUid());
            videoCommentPageParam.setSource(0);
            videoCommentPageParam.setEnableComment(!aweme2.isCmtSwt());
            C092D.LIZIZ(activity).getClass();
            videoCommentPageParam.setPreviousPage(null);
            CommentService.LIZ.getClass();
            videoCommentPageParam.setCommentClose(CommentServiceImpl.LLLL().LLII(aweme2));
            Aweme aweme4 = c1686330tsK.a;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            videoCommentPageParam.setLogPb(C23493092i.LIZ(activity, aid2));
            if (!CommentServiceImpl.LLLL().LLII(aweme2) && !CommentServiceImpl.LLLL().LLILL(aweme2)) {
                z = true;
            } else {
                z = false;
            }
            videoCommentPageParam.setCommentLimited(z);
            videoCommentPageParam.setLandscapeStatus(0);
            videoCommentPageParam.setAwemeType(aweme2.getAwemeType());
            videoCommentPageParam.setForceHideKeyboard(true);
            Lazy lazy = RVCommentDialogHeightOpt.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue() && activity != null) {
                int iLJI = (int) C1DW1.LJI(activity, aweme2);
                View viewFindViewById2 = activity.findViewById(android.R.id.content);
                if (viewFindViewById2 != null) {
                    screenHeight = viewFindViewById2.getHeight();
                } else {
                    screenHeight = UIUtils.getScreenHeight(activity);
                }
                lValueOf = Long.valueOf(screenHeight - iLJI);
            } else {
                lValueOf = null;
            }
            videoCommentPageParam.setCustomHeight(lValueOf);
            videoCommentPageParam.setEnterFullScreen(((Boolean) lazy.getValue()).booleanValue());
            videoCommentPageParam.setCommentListPanelConfig(commentListPanelConfigLIZ);
            videoCommentPageParam.setEnterMethod(c1686330tsK.f);
            videoCommentPageParam.setHintCids(null);
            videoCommentPageParam.setExtra(mapMutableMapOf);
            videoCommentPageParam.setMobExtra(mapMutableMapOf);
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(interfaceC1052840dOZ);
        } else {
            videoCommentPageParam = null;
        }
        this.e = videoCommentPageParam;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (videoCommentPageParam2 = this.e) != null) {
            C092D.LIZIZ(activity2).getClass();
            viewFindViewById = null;
            videoCommentPageParam2.setSearchParams(null);
        } else {
            viewFindViewById = null;
        }
        ?? FindFragmentByTag = getChildFragmentManager().findFragmentByTag("comment_fragment");
        if (FindFragmentByTag != 0) {
            if (FindFragmentByTag instanceof InterfaceC1057810dWa) {
                uV(FindFragmentByTag);
                InterfaceC1057810dWa interfaceC1057810dWa = (InterfaceC1057810dWa) FindFragmentByTag;
                interfaceC1057810dWa.onCommentRootChange(C1050820dLJ.LIZ(c1686330tsK.a));
                interfaceC1057810dWa.onPageParamChange(this.e, true);
            }
        } else {
            VideoCommentPageParam videoCommentPageParam3 = this.e;
            if (videoCommentPageParam3 == null) {
                return;
            }
            CommentService.LIZ.getClass();
            final CommentListFragment commentListFragmentLJIJJ = CommentServiceImpl.LLLL().LJIJJ(videoCommentPageParam3, aweme, false);
            CommentServiceImpl.LLLL().LLLIZZ(getActivity(), CommentColorMode.MODE_LIGHT_OR_DARK);
            if (commentListFragmentLJIJJ instanceof InterfaceC1057810dWa) {
                r0 = commentListFragmentLJIJJ;
            } else {
                r0 = viewFindViewById;
            }
            this.d = r0;
            uV(commentListFragmentLJIJJ);
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.root, commentListFragmentLJIJJ, "comment_fragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            if (vV() && getUserVisibleHint() && (view = getView()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0doF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        commentListFragmentLJIJJ.setUserVisibleHint(true);
                    }
                });
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            viewFindViewById = activity3.findViewById(R.id.saj);
        }
        if (viewFindViewById != null) {
            ViewExtentionKt.LIZIZ(viewFindViewById, !zIsAwemeFromXiGua);
        }
        this.f = true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RelatedVideoViewModel relatedVideoViewModelLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        PageControlViewModel pageControlViewModelLIZ = null;
        if (activity != null) {
            relatedVideoViewModelLIZIZ = C092D.LIZIZ(activity);
        } else {
            relatedVideoViewModelLIZIZ = null;
        }
        this.g = relatedVideoViewModelLIZIZ;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            pageControlViewModelLIZ = C2037507rm.LIZ(activity2);
        }
        this.j = pageControlViewModelLIZ;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c58, viewGroup, false);
    }
}
