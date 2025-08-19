package com.bytedance.ies.ugc.aweme.book.book.vh;

import X.C0VSS;
import X.C10EW;
import X.C10KV;
import X.C14KB;
import X.C16EP;
import X.C19257410Fl;
import X.C19257510Fm;
import X.C19257910Fq;
import X.C21629519e6;
import X.C2180481AFf;
import X.C2227308hI;
import X.C996940bwP;
import X.CallableC793120Ux9;
import X.InterfaceC1334070kiA;
import Y.ACListenerS12S0301000_38;
import Y.ACListenerS16S0200000_2;
import Y.AContinuationS676S0100000_28;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookDetailFeedItemHolder extends RecyclerView.ViewHolder implements C10KV<Aweme> {
    public final QContext a;
    public final C2180481AFf<Aweme, ?, ?> b;
    public final IDetailFeedListener c;
    public final SmartImageView d;
    public final SmartImageView e;
    public final SmartImageView f;
    public final DmtTextView g;
    public final Context h;
    public final Lazy i;
    public final Lazy j;
    public Aweme k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS175S0100000_38 f7600m;
    public final Lazy n;

    public final LearningBookDetailViewModel i2() {
        return (LearningBookDetailViewModel) this.j.getValue();
    }

    @Override // X.C10KV
    public final void unbind() {
        MutableLiveData<Boolean> mutableLiveData;
        ((C19257410Fl) this.i.getValue()).a.removeObserver((Observer) this.n.getValue());
        LearningBookDetailViewModel learningBookDetailViewModelI2 = i2();
        if (learningBookDetailViewModelI2 != null && (mutableLiveData = learningBookDetailViewModelI2.f) != null) {
            mutableLiveData.removeObserver(this.f7600m);
        }
    }

    public final void j2() {
        Aweme aweme = this.k;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
            aweme = null;
        }
        AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.05OW
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.j2();
            }
        };
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.h;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aweme.getAid());
            c0vss.LIZ.putString("log_pb", C14KB.LIZIZ(null, aweme.getAid()));
            AccountProxyService.showLogin(context, "book_detail", "click_like", c0vss.LIZ, onLoginCallback);
            return;
        }
        Aweme aweme3 = this.k;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
            aweme3 = null;
        }
        if (aweme3.getUserDigg() == 0) {
            Aweme aweme4 = this.k;
            if (aweme4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aweme");
                aweme4 = null;
            }
            if (aweme4.isCanPlay()) {
                Aweme aweme5 = this.k;
                if (aweme5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aweme");
                    aweme5 = null;
                }
                if (!aweme5.isDelete()) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    Aweme aweme6 = this.k;
                    if (aweme6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("aweme");
                        aweme6 = null;
                    }
                    if (privacyPermissionService.LIZ(aweme6)) {
                        DmtToast.makeNeutralToast(this.h, R.string.__res_0x7f116c94).show();
                        return;
                    }
                    k2(true);
                    Aweme aweme7 = this.k;
                    if (aweme7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("aweme");
                    } else {
                        aweme2 = aweme7;
                    }
                    h2(aweme2, true);
                    return;
                }
            }
            DmtToast.makeNeutralToast(this.h, R.string.__res_0x7f115056).show();
            return;
        }
        k2(false);
        Aweme aweme8 = this.k;
        if (aweme8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
        } else {
            aweme2 = aweme8;
        }
        h2(aweme2, false);
    }

    public final void k2(boolean z) {
        this.f.setSelected(z);
        Aweme aweme = this.k;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
            aweme = null;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            this.g.setText(CommonUtilsKt.LJFF(Long.valueOf(statistics.getDiggCount()), AFLambdaS324S0000000_26.get$arr$(13)));
        }
    }

    public final void h2(final Aweme aweme, boolean z) {
        final int i;
        String str;
        String str2;
        final C19257410Fl c19257410Fl = (C19257410Fl) this.i.getValue();
        int iLIZ = C16EP.LIZ("book_detail");
        c19257410Fl.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final boolean z2 = true;
        if (C19257910Fq.LIZ(aweme)) {
            i = 0;
        } else {
            aweme.getUserDigg();
            i = 1;
        }
        MutableLiveData<C19257510Fm> mutableLiveData = c19257410Fl.a;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        mutableLiveData.setValue(new C19257510Fm(aid, !C19257910Fq.LIZ(aweme), true));
        Task.callInBackground(new CallableC793120Ux9(i, iLIZ, aweme)).continueWith(new AContinuationS676S0100000_28(new InterfaceC1334070kiA() { // from class: X.10Fk
            @Override // X.InterfaceC1334070kiA
            public final void onSuccess() {
                MutableLiveData<C19257510Fm> mutableLiveData2 = c19257410Fl.a;
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                mutableLiveData2.setValue(new C19257510Fm(aid2, C19257910Fq.LIZ(aweme), false));
            }

            @Override // X.InterfaceC1334070kiA
            public final void onFail() {
                int userDigg;
                if (z2) {
                    userDigg = i;
                } else {
                    userDigg = aweme.getUserDigg();
                }
                MutableLiveData<C19257510Fm> mutableLiveData2 = c19257410Fl.a;
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                boolean z3 = true;
                if (userDigg != 1) {
                    z3 = false;
                }
                mutableLiveData2.setValue(new C19257510Fm(aid2, z3, false));
            }
        }, 5), Task.UI_THREAD_EXECUTOR);
        if (z) {
            str = "like";
        } else {
            str = "like_cancel";
        }
        String aid2 = aweme.getAid();
        String authorUid = aweme.getAuthorUid();
        LearningBookDetailViewModel learningBookDetailViewModelI2 = i2();
        BookDetailParams bookDetailParamsZk1 = null;
        if (learningBookDetailViewModelI2 != null) {
            str2 = learningBookDetailViewModelI2.d;
        } else {
            str2 = null;
        }
        String strLIZIZ = C14KB.LIZIZ(null, aweme.getAid());
        LearningBookDetailViewModel learningBookDetailViewModelI22 = i2();
        if (learningBookDetailViewModelI22 != null) {
            bookDetailParamsZk1 = learningBookDetailViewModelI22.Zk1();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "book_detail");
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("book_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("log_pb", str2);
        eventMapBuilderNewBuilder.appendParam("aweme_type", strLIZIZ);
        C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailParamsZk1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "mobBookDetailLikeOrLikeCancel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClickEvent(int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            r13 = this;
            com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel r0 = r13.i2()
            r4 = 0
            if (r0 == 0) goto Lb1
            com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r3 = r0.Zk1()
            if (r3 == 0) goto Lb2
            java.lang.String r0 = r3.getPreviousEnterFrom()
        L11:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto La6
            if (r3 == 0) goto Lae
            java.lang.String r5 = r3.getPreviousEnterFrom()
        L1d:
            java.lang.String r6 = "book_detail_page_video_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "book_detail"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "previous_enter_from"
            r2.appendParam(r0, r5)
            if (r3 == 0) goto La4
            java.lang.String r1 = r3.getFromGroupId()
        L35:
            java.lang.String r0 = "from_group_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto La2
            java.lang.String r1 = r3.getFromAuthorId()
        L40:
            java.lang.String r0 = "from_author_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto La0
            java.lang.String r1 = r3.getEnterMethod()
        L4b:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto L9e
            java.lang.String r1 = r3.getBookId()
        L56:
            java.lang.String r0 = "book_id"
            r2.appendParam(r0, r1)
            if (r15 == 0) goto L9c
            java.lang.String r1 = r15.getAid()
        L61:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            if (r15 == 0) goto L9a
            java.lang.String r1 = r15.getAuthorUid()
        L6c:
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            if (r15 == 0) goto L7b
            int r0 = r15.getAwemeType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L7b:
            java.lang.String r0 = "aweme_type"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "rank"
            r2.appendParam(r0, r14)
            X.C10EW.LIZ(r2, r3)
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r9 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r10 = "bookVideoClick"
            java.lang.String r11 = "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L9a:
            r1 = r4
            goto L6c
        L9c:
            r1 = r4
            goto L61
        L9e:
            r1 = r4
            goto L56
        La0:
            r1 = r4
            goto L4b
        La2:
            r1 = r4
            goto L40
        La4:
            r1 = r4
            goto L35
        La6:
            if (r3 == 0) goto Lae
            java.lang.String r5 = r3.getEnterFrom()
            goto L1d
        Lae:
            r5 = r4
            goto L1d
        Lb1:
            r3 = r4
        Lb2:
            r0 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.book.book.vh.BookDetailFeedItemHolder.onClickEvent(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onShowEvent(int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            r13 = this;
            com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel r0 = r13.i2()
            r4 = 0
            if (r0 == 0) goto Lb1
            com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r3 = r0.Zk1()
            if (r3 == 0) goto Lb2
            java.lang.String r0 = r3.getPreviousEnterFrom()
        L11:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto La6
            if (r3 == 0) goto Lae
            java.lang.String r5 = r3.getPreviousEnterFrom()
        L1d:
            java.lang.String r6 = "book_detail_page_video_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "book_detail"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "previous_enter_from"
            r2.appendParam(r0, r5)
            if (r3 == 0) goto La4
            java.lang.String r1 = r3.getFromGroupId()
        L35:
            java.lang.String r0 = "from_group_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto La2
            java.lang.String r1 = r3.getFromAuthorId()
        L40:
            java.lang.String r0 = "from_author_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto La0
            java.lang.String r1 = r3.getEnterMethod()
        L4b:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto L9e
            java.lang.String r1 = r3.getBookId()
        L56:
            java.lang.String r0 = "book_id"
            r2.appendParam(r0, r1)
            if (r15 == 0) goto L9c
            java.lang.String r1 = r15.getAid()
        L61:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            if (r15 == 0) goto L9a
            java.lang.String r1 = r15.getAuthorUid()
        L6c:
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            if (r15 == 0) goto L7b
            int r0 = r15.getAwemeType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L7b:
            java.lang.String r0 = "aweme_type"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "rank"
            r2.appendParam(r0, r14)
            X.C10EW.LIZ(r2, r3)
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r9 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r10 = "bookVideoShow"
            java.lang.String r11 = "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L9a:
            r1 = r4
            goto L6c
        L9c:
            r1 = r4
            goto L61
        L9e:
            r1 = r4
            goto L56
        La0:
            r1 = r4
            goto L4b
        La2:
            r1 = r4
            goto L40
        La4:
            r1 = r4
            goto L35
        La6:
            if (r3 == 0) goto Lae
            java.lang.String r5 = r3.getEnterFrom()
            goto L1d
        Lae:
            r5 = r4
            goto L1d
        Lb1:
            r3 = r4
        Lb2:
            r0 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.book.book.vh.BookDetailFeedItemHolder.onShowEvent(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C10KV
    public final void bind(Aweme aweme, final int i, List payloads) {
        LifecycleOwner viewLifecycleOwner;
        LearningBookDetailViewModel learningBookDetailViewModelI2;
        MutableLiveData<Boolean> mutableLiveData;
        Aweme item = aweme;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.k = item;
        this.l = i;
        DummyImageDisplayListener dummyImageDisplayListener = new DummyImageDisplayListener() { // from class: X.108D
            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                if (C192272103v.LJII <= 0) {
                    C192272103v.LJII = System.currentTimeMillis();
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                String message;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                Task.callInBackground(new C0GAY(1, String.valueOf(uri), message));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                int i2 = i;
                if (i2 >= 0 && i2 < 3) {
                    int i3 = C192272103v.LJIIJJI - 1;
                    C192272103v.LJIIJJI = i3;
                    if (i3 <= 0) {
                        C192272103v.LJIIIIZZ = System.currentTimeMillis();
                        C192272103v.LIZIZ();
                    }
                }
                Task.callInBackground(new C0GAY(0, String.valueOf(uri), null));
            }
        };
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C996940bwP.LIZIZ(item).LIZ));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.intoImageView(this.d);
        lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
        int screenWidth = (ScreenUtils.getScreenWidth(this.h) - DuxUnitExtensionKt.dp2px(4)) / 3;
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        layoutParams.width = screenWidth;
        layoutParams.height = (int) (screenWidth / 0.73d);
        SmartImageView smartImageView = this.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS12S0301000_38(smartImageView, this, item, i, 0));
        if (C21629519e6.LJJJIL(item)) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        SmartImageView smartImageView2 = this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS16S0200000_2(smartImageView2, this, 210));
        DmtTextView dmtTextView = this.g;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, this, 211));
        DmtTextView dmtTextView2 = this.g;
        AwemeStatistics statistics = item.getStatistics();
        Long lValueOf = null;
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getDiggCount());
        }
        dmtTextView2.setText(CommonUtilsKt.LJFF(lValueOf, new ALambdaS869S0100000_38(this, 28)));
        this.f.setVisibility(0);
        k2(C19257910Fq.LIZ(item));
        onShowEvent(i, item);
        Fragment fragment = this.a.getUiManager().getFragment();
        if (fragment != null) {
            ((C19257410Fl) this.i.getValue()).a.observe(fragment, (Observer) this.n.getValue());
        }
        Fragment fragment2 = this.a.getUiManager().getFragment();
        if (fragment2 != null && (viewLifecycleOwner = fragment2.getViewLifecycleOwner()) != null && (learningBookDetailViewModelI2 = i2()) != null && (mutableLiveData = learningBookDetailViewModelI2.f) != null) {
            mutableLiveData.observe(viewLifecycleOwner, this.f7600m);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookDetailFeedItemHolder(View itemView, QContext qContext, C2180481AFf<Aweme, ?, ?> manager, IDetailFeedListener feedListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(feedListener, "feedListener");
        this.a = qContext;
        this.b = manager;
        this.c = feedListener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oko);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.okp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.okq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.okt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.h = context;
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 31));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 29));
        this.l = -1;
        this.f7600m = new AObjectS175S0100000_38(this, 2);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 30));
    }
}
