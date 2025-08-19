package com.ss.android.ugc.aweme.o.comment.core.uimodule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.presenter.CommentCommonPresenter;
import com.ss.android.ugc.aweme.o.comment.core.viewmodel.CommentViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CommentUIModule extends QUIModule {
    public final String a;
    public final List<QIPresenter> b;
    public final List<QUIModule> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final String str = this.a;
        qGroupPresenter.add(new BaseCommentPresenter(str) { // from class: X.14Kl
            public final String j;

            {
                Intrinsics.checkNotNullParameter(str, "host");
                this.j = str;
            }

            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            public final void LJJIJIL(QModel model, C14C6 commentParams) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(commentParams, "commentParams");
                CommentViewModel commentViewModel = this.i;
                if (commentViewModel != null) {
                    EventBusWrapper.unregister(commentViewModel);
                    commentViewModel.g = null;
                    commentViewModel.h = null;
                    commentViewModel.f = null;
                    C20289714Km.LIZIZ(commentViewModel.k);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIJIIJIL(com.ss.android.ugc.aweme.kiwi.model.QModel r9, X.C14C6 r10) {
                /*
                    r8 = this;
                    java.lang.String r0 = "model"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "commentParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
                    androidx.fragment.app.Fragment r0 = r0.getFragment()
                    r5 = 0
                    if (r0 == 0) goto L1b
                    androidx.lifecycle.Lifecycle r4 = r0.getLifecycle()
                    if (r4 != 0) goto L2d
                L1b:
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
                    androidx.fragment.app.FragmentActivity r1 = r0.activity()
                    boolean r0 = r1 instanceof androidx.activity.ComponentActivity
                    if (r0 == 0) goto La0
                    if (r1 == 0) goto La0
                    androidx.lifecycle.Lifecycle r4 = r1.getLifecycle()
                L2d:
                    com.ss.android.ugc.aweme.o.comment.core.viewmodel.CommentViewModel r7 = r8.i
                    if (r7 == 0) goto L9c
                    java.lang.String r1 = r8.j
                    java.lang.String r0 = "host"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r7)
                    r7.g = r9
                    r7.h = r10
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
                    r7.f = r0
                    com.ss.android.ugc.aweme.o.common.logger.LoggerType r0 = com.ss.android.ugc.aweme.o.common.logger.LoggerType.COMMENT
                    X.0kuC r0 = X.C1341520kuB.LIZ(r1, r0)
                    r7.a = r0
                    X.0lHF r6 = new X.0lHF
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.f
                    if (r0 == 0) goto L59
                    java.lang.String r3 = r0.getAid()
                    if (r3 != 0) goto L5b
                L59:
                    java.lang.String r3 = ""
                L5b:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.f
                    if (r0 == 0) goto L9d
                    com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
                    if (r0 == 0) goto L9d
                    long r1 = r0.getCommentCount()
                L69:
                    X.0lHJ r0 = new X.AbstractC1355850lHI() { // from class: X.0lHJ
                        static {
                            /*
                                X.0lHJ r0 = new X.0lHJ
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.0lHJ) X.0lHJ.LIZ X.0lHJ
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1355860lHJ.<clinit>():void");
                        }

                        {
                            /*
                                r0 = this;
                                r0.<init>()
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1355860lHJ.<init>():void");
                        }
                    }
                    r6.<init>(r3, r1, r0)
                    androidx.lifecycle.MutableLiveData<X.0lHF> r0 = r7.i
                    r0.postValue(r6)
                    X.14Kn r2 = r7.k
                    if (r2 == 0) goto L9c
                    java.util.WeakHashMap<X.14Ks, X.14Kq> r1 = X.C20289714Km.LIZ
                    boolean r0 = r1.containsKey(r2)
                    if (r0 != 0) goto L9c
                    if (r4 == 0) goto L89
                    X.14Kp r5 = new X.14Kp
                    r5.<init>(r2)
                    r4.addObserver(r5)
                L89:
                    X.14Kq r0 = new X.14Kq
                    r0.<init>(r2, r4, r5)
                    r1.put(r2, r0)
                    X.0m0e r1 = X.C20289714Km.LIZIZ
                    boolean r0 = com.ss.android.ugc.aweme.utils.EventBusWrapper.isRegistered(r1)
                    if (r0 != 0) goto L9c
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r1)
                L9c:
                    return
                L9d:
                    r1 = 0
                    goto L69
                La0:
                    r4 = r5
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20289614Kl.LJJIJIIJIL(com.ss.android.ugc.aweme.kiwi.model.QModel, X.14C6):void");
            }
        });
        qGroupPresenter.add(new CommentCommonPresenter(this.a));
        List<QIPresenter> list = this.b;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                qGroupPresenter.add((QIPresenter) it.next());
            }
        }
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentUIModule(int i, String host, List list, List list2) {
        super(i);
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = host;
        this.b = list;
        this.c = list2;
    }
}
