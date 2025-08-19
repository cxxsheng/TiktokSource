package com.ss.android.ugc.aweme.comment.entertainment;

import X.AbstractC1060640db9;
import X.C1041280d5v;
import X.C846500X2n;
import X.InterfaceC1042800d8N;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class EntertainmentCommentListFragment extends AbstractC1060640db9 {
    public AnnieXLynxView h;
    public ConstraintLayout j;
    public String k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public JsonObject f8975m;
    public Disposable n;
    public boolean o;

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/entertainment/EntertainmentCommentListFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EntertainmentCommentListFragment";
    }

    @Override // X.AbstractC1060640db9
    public final void onTabUnSelected() {
    }

    @Override // X.AbstractC1060640db9
    public final int uV() {
        return 15;
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        return xV((ViewGroup) view);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        this.n = null;
        AnnieXLynxView annieXLynxView = this.h;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.h = null;
        this.f8975m = null;
    }

    public final void zV() {
        CommentColorMode commentColorModeYk1;
        String str;
        AnnieXLynxView annieXLynxView = this.h;
        if (annieXLynxView != null) {
            JsonObject jsonObject = new JsonObject();
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(getActivity());
            if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            int i = C846500X2n.LIZ[commentColorModeYk1.ordinal()];
            if (i != 1 && i == 2) {
                str = "dark";
            } else {
                str = "light";
            }
            jsonObject.addProperty("comment_panel_theme", str);
            annieXLynxView.updateData(jsonObject.toString());
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        String extra;
        AnchorInfo anchorInfo;
        String string = "";
        try {
            Aweme aweme = this.c;
            if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
                extra = "";
            }
            String strOptString = new JSONObject(extra).optString("ent_comment_tab");
            long jOptInt = new JSONObject(strOptString).optInt("total");
            StringBuilder sb = new StringBuilder();
            sb.append(new JSONObject(strOptString).optString(MiPushMessage.KEY_TITLE));
            sb.append(' ');
            String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(jOptInt));
            if (StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
                displayCount = StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
            }
            sb.append((Object) displayCount);
            string = sb.toString();
            Result.m1866constructorimpl(Unit.INSTANCE);
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ent3.ent11", "gtabdis1tit", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return string;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e7  */
    @Override // X.AbstractC1060640db9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refresh() {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment.refresh():void");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        super.onCommentRootChange(commentRoot);
        ICommentListPageContainer iCommentListPageContainer = this.g;
        if (iCommentListPageContainer != null) {
            iCommentListPageContainer.Lo(this);
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
        this.o = z;
        AnnieXLynxView annieXLynxView = this.h;
        if (annieXLynxView != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("is_full_screen", Integer.valueOf(z ? 1 : 0));
            annieXLynxView.updateData(jsonObject.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0d8M] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(getActivity());
        if (commentColorViewModelLIZIZ != 0) {
            commentColorViewModelLIZIZ.bl1(this, new InterfaceC1042800d8N() { // from class: X.0d8M
                @Override // X.InterfaceC1042800d8N
                public final void s1(CommentColorMode mode) {
                    Intrinsics.checkNotNullParameter(mode, "mode");
                    this.a.zV();
                }
            });
        }
    }

    public final RecyclerView xV(ViewGroup viewGroup) {
        RecyclerView recyclerViewXV;
        if (viewGroup instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) viewGroup;
            if (recyclerView.isAttachedToWindow()) {
                return recyclerView;
            }
        }
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return null;
        }
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) {
                RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (recyclerView2.isAttachedToWindow()) {
                    return recyclerView2;
                }
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (recyclerViewXV = xV((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                return recyclerViewXV;
            }
            i++;
        } while (i < childCount);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabSelected(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r6 = "optString(...)"
            java.lang.String r4 = ""
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L45
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.c     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Throwable -> L45
            if (r0 != 0) goto L17
        L16:
            r0 = r4
        L17:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "ent_comment_tab"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> L45
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L45
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "title"
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Throwable -> L45
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Throwable -> L45
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L42
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = "media_type"
            java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Throwable -> L42
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)     // Catch: java.lang.Throwable -> L42
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L49
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L49
            goto L5c
        L42:
            r7 = move-exception
            r3 = r4
            goto L4a
        L45:
            r7 = move-exception
            r3 = r4
            r5 = r4
            goto L4a
        L49:
            r7 = move-exception
        L4a:
            java.lang.String r6 = "c.s.a.u.aw.com4.ent3.ent11"
            java.lang.String r2 = "men"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r0)
        L5c:
            java.lang.String r6 = "comment_panel_ysz_tab_into"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r13.d
            if (r0 == 0) goto Lbe
            java.lang.String r1 = r0.getEnterFrom()
        L6a:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_comment"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "ysz_tab_label"
            r2.appendParam(r0, r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.c
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.getTitle()
            if (r1 != 0) goto L8c
        L8b:
            r1 = r4
        L8c:
            java.lang.String r0 = "ysz_name"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.c
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto La2
            r4 = r0
        La2:
            java.lang.String r0 = "ysz_cid"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "ysz_type"
            r2.appendParam(r0, r3)
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment"
            java.lang.String r9 = "com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment"
            java.lang.String r10 = "mobEnter"
            java.lang.String r11 = "()V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        Lbe:
            r1 = 0
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment.onTabSelected(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentPageShow(android.app.Activity r14, java.lang.Integer r15) {
        /*
            r13 = this;
            java.lang.String r6 = "optString(...)"
            java.lang.String r4 = ""
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L45
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.c     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Throwable -> L45
            if (r0 != 0) goto L17
        L16:
            r0 = r4
        L17:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "ent_comment_tab"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> L45
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L45
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "title"
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Throwable -> L45
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Throwable -> L45
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L42
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = "media_type"
            java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Throwable -> L42
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)     // Catch: java.lang.Throwable -> L42
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L49
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L49
            goto L5c
        L42:
            r7 = move-exception
            r3 = r4
            goto L4a
        L45:
            r7 = move-exception
            r3 = r4
            r5 = r4
            goto L4a
        L49:
            r7 = move-exception
        L4a:
            java.lang.String r6 = "c.s.a.u.aw.com4.ent3.ent11"
            java.lang.String r2 = "ments"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r0)
        L5c:
            java.lang.String r6 = "comment_panel_ysz_tab_icon_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r13.d
            if (r0 == 0) goto Lbe
            java.lang.String r1 = r0.getEnterFrom()
        L6a:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_comment"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "ysz_tab_label"
            r2.appendParam(r0, r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.c
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.getTitle()
            if (r1 != 0) goto L8c
        L8b:
            r1 = r4
        L8c:
            java.lang.String r0 = "ysz_name"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.c
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto La2
            r4 = r0
        La2:
            java.lang.String r0 = "ysz_cid"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "ysz_type"
            r2.appendParam(r0, r3)
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment"
            java.lang.String r9 = "com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment"
            java.lang.String r10 = "mobEntranceShow"
            java.lang.String r11 = "()V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        Lbe:
            r1 = 0
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentListFragment.onCommentPageShow(android.app.Activity, java.lang.Integer):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0425, null, false);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
