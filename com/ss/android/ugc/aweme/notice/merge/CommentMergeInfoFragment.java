package com.ss.android.ugc.aweme.notice.merge;

import X.C1078030e3C;
import X.C1313104yE;
import X.C1EKQ;
import X.C407500Frd;
import X.InterfaceC1512505pI;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.notice.merge.CommentMergeApi;
import com.ss.android.ugc.aweme.notice.merge.CommentMergeInfoFragment;
import com.ss.android.ugc.aweme.notice.merge.CommentMergeViewModel;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class CommentMergeInfoFragment extends AmeBaseFragment {
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d;
    public String e;
    public int f;
    public final String g;
    public DmtStatusView.Builder h;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/notice/merge/CommentMergeInfoFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentMergeInfoFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        this.c.clear();
    }

    public final C1078030e3C uV() {
        return (C1078030e3C) this.d.getValue();
    }

    public CommentMergeInfoFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 661));
        this.e = "";
        this.f = -1;
        this.g = "CommentMergeInfoFragment";
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 662));
    }

    public final void onRefresh() {
        int i;
        final CommentMergeViewModel commentMergeViewModel = (CommentMergeViewModel) this.j.getValue();
        String nid = this.e;
        int i2 = this.f;
        commentMergeViewModel.getClass();
        Intrinsics.checkNotNullParameter(nid, "nid");
        if (i2 != 29 && i2 != 30) {
            if (i2 != 33) {
                i = 0;
            } else {
                i = 2;
            }
        } else {
            i = 1;
        }
        commentMergeViewModel.e = Integer.valueOf(i);
        CommentMergeApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CommentMergeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Integer num = commentMergeViewModel.e;
        Intrinsics.checkNotNull(num);
        Single.fromObservable(((CommentMergeApi) objCreate).queryCommentMergeList(nid, 0, 20, num.intValue())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C407500Frd>() { // from class: X.0e3U
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                commentMergeViewModel.a.setValue(C1078240e3X.LIZ);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                commentMergeViewModel.a.setValue(new C1078230e3W(new Exception()));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C407500Frd c407500Frd) {
                boolean z;
                long jIntValue;
                C407500Frd resp = c407500Frd;
                Intrinsics.checkNotNullParameter(resp, "resp");
                Integer numLIZLLL = resp.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 0) {
                    C1070810drY c1070810drY = commentMergeViewModel.b;
                    Integer numLIZJ = resp.LIZJ();
                    boolean z2 = false;
                    if (numLIZJ != null && numLIZJ.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1070810drY.LIZ = z;
                    Integer numLIZIZ = resp.LIZIZ();
                    if (numLIZIZ != null) {
                        jIntValue = numLIZIZ.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    c1070810drY.LIZIZ = jIntValue;
                    commentMergeViewModel.c = resp.LIZ();
                    NextLiveData<AbstractC1078260e3Z> nextLiveData = commentMergeViewModel.a;
                    List<Comment> listLIZ = resp.LIZ();
                    Integer numLIZJ2 = resp.LIZJ();
                    if (numLIZJ2 != null && numLIZJ2.intValue() == 1) {
                        z2 = true;
                    }
                    nextLiveData.setValue(new C1078220e3V(new C851360XLf(listLIZ, z2, true, 1)));
                    return;
                }
                commentMergeViewModel.a.setValue(new C1078230e3W(new Exception()));
            }
        });
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("notice_id")) == null) {
            string = "";
        }
        this.e = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("comment_notice_type");
        } else {
            i = -1;
        }
        this.f = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[Catch: Exception -> 0x0079, TryCatch #1 {Exception -> 0x0079, blocks: (B:6:0x0017, B:8:0x001d, B:10:0x0021, B:11:0x0023, B:13:0x0027, B:18:0x0030, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:25:0x0040, B:27:0x0047, B:28:0x0051, B:30:0x0057, B:32:0x0069), top: B:61:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: Exception -> 0x0079, TryCatch #1 {Exception -> 0x0079, blocks: (B:6:0x0017, B:8:0x001d, B:10:0x0021, B:11:0x0023, B:13:0x0027, B:18:0x0030, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:25:0x0040, B:27:0x0047, B:28:0x0051, B:30:0x0057, B:32:0x0069), top: B:61:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057 A[Catch: Exception -> 0x0079, TryCatch #1 {Exception -> 0x0079, blocks: (B:6:0x0017, B:8:0x001d, B:10:0x0021, B:11:0x0023, B:13:0x0027, B:18:0x0030, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:25:0x0040, B:27:0x0047, B:28:0x0051, B:30:0x0057, B:32:0x0069), top: B:61:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentEvent(X.C1051100dLl r12) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notice.merge.CommentMergeInfoFragment.onCommentEvent(X.0dLl):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, android.view.View, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Drawable drawable;
        Drawable drawable2;
        C1EKQ c1ekq;
        Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF(" ");
        builder.desc(R.string.__res_0x7f110b62);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3249));
        this.h = builderCreateDefaultBuilder;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.j_e);
        recyclerView.setAdapter(uV());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        uV().o = new InterfaceC1512505pI() { // from class: X.0e3S
            @Override // X.InterfaceC1512505pI
            public final void loadMore() throws Throwable {
                int i;
                if (((CommentMergeViewModel) this.a.j.getValue()).b.LIZ) {
                    final CommentMergeViewModel commentMergeViewModel = (CommentMergeViewModel) this.a.j.getValue();
                    CommentMergeInfoFragment commentMergeInfoFragment = this.a;
                    String nid = commentMergeInfoFragment.e;
                    int i2 = commentMergeInfoFragment.f;
                    commentMergeViewModel.getClass();
                    Intrinsics.checkNotNullParameter(nid, "nid");
                    if (i2 != 29 && i2 != 30) {
                        if (i2 != 33) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                    commentMergeViewModel.e = Integer.valueOf(i);
                    CommentMergeApi.LIZ.getClass();
                    Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CommentMergeApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    int i3 = (int) commentMergeViewModel.b.LIZIZ;
                    Integer num = commentMergeViewModel.e;
                    Intrinsics.checkNotNull(num);
                    Single.fromObservable(((CommentMergeApi) objCreate).queryCommentMergeList(nid, i3, 20, num.intValue())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C407500Frd>() { // from class: X.0e3T
                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            commentMergeViewModel.a.setValue(C1078240e3X.LIZ);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            commentMergeViewModel.a.setValue(new C1078230e3W(new Exception()));
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(C407500Frd c407500Frd) {
                            boolean z;
                            long jIntValue;
                            boolean z2;
                            String cid;
                            String cid2;
                            C407500Frd resp = c407500Frd;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            Integer numLIZLLL = resp.LIZLLL();
                            if (numLIZLLL != null && numLIZLLL.intValue() == 0) {
                                C1070810drY c1070810drY = commentMergeViewModel.b;
                                Integer numLIZJ = resp.LIZJ();
                                if (numLIZJ != null && numLIZJ.intValue() == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1070810drY.LIZ = z;
                                Integer numLIZIZ = resp.LIZIZ();
                                if (numLIZIZ != null) {
                                    jIntValue = numLIZIZ.intValue();
                                } else {
                                    jIntValue = 0;
                                }
                                c1070810drY.LIZIZ = jIntValue;
                                CommentMergeViewModel commentMergeViewModel2 = commentMergeViewModel;
                                List<? extends Comment> list = commentMergeViewModel2.c;
                                List<Comment> listLIZ = resp.LIZ();
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList = new ArrayList();
                                if (list != null) {
                                    for (Comment comment : list) {
                                        if (comment != null) {
                                            cid2 = comment.getCid();
                                        } else {
                                            cid2 = null;
                                        }
                                        hashSet.add(cid2);
                                        arrayList.add(comment);
                                    }
                                }
                                if (listLIZ != null) {
                                    for (Comment comment2 : listLIZ) {
                                        if (comment2 != null) {
                                            cid = comment2.getCid();
                                        } else {
                                            cid = null;
                                        }
                                        if (hashSet.add(cid)) {
                                            arrayList.add(comment2);
                                        }
                                    }
                                }
                                commentMergeViewModel2.c = arrayList;
                                CommentMergeViewModel commentMergeViewModel3 = commentMergeViewModel;
                                NextLiveData<AbstractC1078260e3Z> nextLiveData = commentMergeViewModel3.a;
                                List<? extends Comment> list2 = commentMergeViewModel3.c;
                                Integer numLIZJ2 = resp.LIZJ();
                                if (numLIZJ2 != null && numLIZJ2.intValue() == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                nextLiveData.setValue(new C1078220e3V(new C851360XLf(list2, z2, false, 1)));
                                return;
                            }
                            commentMergeViewModel.a.setValue(new C1078230e3W(new Exception()));
                        }
                    });
                }
            }
        };
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(this.h);
        if (this.f == 30) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LLJJJJ() && getContext() != null) {
                C1EKQ c1ekq2 = new C1EKQ(uV());
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                int size = 0;
                ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d04e6, (ViewGroup) _$_findCachedViewById(R.id.j_e), false);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Context context2 = getContext();
                RenamedSparseArrayCompat<View> renamedSparseArrayCompat = null;
                if (context2 != null) {
                    drawable = ContextCompat.getDrawable(context2, R.color.__res_0x7f060007);
                } else {
                    drawable = null;
                }
                Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(drawable);
                T t2 = objectRef.element;
                RenamedSparseArrayCompat<View> renamedSparseArrayCompat2 = c1ekq2.a;
                renamedSparseArrayCompat2.put(renamedSparseArrayCompat2.size() + 100000, t2);
                c1ekq2.notifyItemRangeChanged(0, c1ekq2.LLLLIL());
                ((RecyclerView) _$_findCachedViewById(R.id.j_e)).setAdapter(c1ekq2);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) objectRef.element, R.id.sbw);
                Context context3 = getContext();
                if (context3 != null) {
                    drawable2 = ContextCompat.getDrawable(context3, R.drawable.__res_0x7f082ecc);
                    if (drawable2 != null) {
                        DrawableCompat.wrap(drawable2);
                        Drawable drawableMutate = drawable2.mutate();
                        if (drawableMutate != null && (context = getContext()) != null) {
                            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                        }
                    }
                } else {
                    drawable2 = null;
                }
                imageView.setImageDrawable(drawable2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS26S0200000_13(objectRef, c1ekq2, 75));
                RecyclerView.Adapter adapter = ((RecyclerView) _$_findCachedViewById(R.id.j_e)).getAdapter();
                if ((adapter instanceof C1EKQ) && (c1ekq = (C1EKQ) adapter) != null) {
                    renamedSparseArrayCompat = c1ekq.a;
                }
                CommentMergeViewModel commentMergeViewModel = (CommentMergeViewModel) this.j.getValue();
                if (renamedSparseArrayCompat != null) {
                    size = renamedSparseArrayCompat.size();
                }
                commentMergeViewModel.f = size;
            }
        }
        ((CommentMergeViewModel) this.j.getValue()).a.observe(this, new C1313104yE(new ALambdaS908S0100000_24(this, 569)));
        onRefresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0538, viewGroup, false);
    }
}
