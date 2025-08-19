package com.ss.android.ugc.aweme.privacy.permissionpanel.items;

import X.C1DBJ;
import X.C1DBK;
import X.C1DBL;
import X.C1DBM;
import X.C1DBN;
import X.C1DBO;
import X.C2255581DAb;
import X.C2255591DAc;
import X.C2255601DAd;
import X.C2255611DAe;
import X.C2255621DAf;
import X.C2255631DAg;
import X.InterfaceC2255701DAn;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.CommonVisiblePermissionItemPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.CloseFriendsPermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.ExcludePermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.MateDontSharePermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.PartSeePermissionPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PermissionItemFactory {
    public static final PermissionItemFactory LIZ = new PermissionItemFactory();
    public static final Map<PermissionItemType, InterfaceC2255701DAn> LIZIZ = new LinkedHashMap();

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<C2255621DAf> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, C2255621DAf.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C2255621DAf invoke() {
            return new C2255621DAf();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$10, reason: invalid class name */
    public /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function0<C2255601DAd> {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        public AnonymousClass10() {
            super(0, C2255601DAd.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DAd] */
        @Override // kotlin.jvm.functions.Function0
        public final C2255601DAd invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DAd
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new CommonVisiblePermissionItemPresenter(permissionItemParams, params) { // from class: X.1DAY
                        public final C1DAH LJII;

                        @Override // X.C1DAW
                        public final C1DAJ LJIIIIZZ() {
                            return this.LJII;
                        }

                        @Override // X.C1DAW
                        public final void LJIIJJI() {
                            super.LJIIJJI();
                            C1300700jqL c1300700jqLLJI = LJI();
                            if (c1300700jqLLJI != null) {
                                c1300700jqLLJI.Yk1(this.LIZIZ.LIZIZ.getValue());
                            }
                            LIZLLL();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.1DAH] */
                        {
                            super(permissionItemParams, params);
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                            this.LJII = new C1DAI(permissionItemParams, params) { // from class: X.1DAH
                                @Override // X.C1DAI
                                public final String LJFF() {
                                    String str;
                                    StringBuilder sb = new StringBuilder();
                                    Map<String, String> map = AnonymousClass1165.LIZ;
                                    if (this.LIZ.isMoment()) {
                                        str = "mate_moment";
                                    } else {
                                        str = "mate";
                                    }
                                    String strLIZ = AnonymousClass1165.LIZ(str);
                                    if (strLIZ != null && strLIZ.length() != 0) {
                                        sb.append(strLIZ);
                                    } else {
                                        sb.append(LIZJ(R.string.__res_0x7f116bec));
                                    }
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    return string;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(permissionItemParams, params);
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                                }
                            };
                        }
                    };
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$11, reason: invalid class name */
    public /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements Function0<C1DBN> {
        public static final AnonymousClass11 INSTANCE = new AnonymousClass11();

        public AnonymousClass11() {
            super(0, C1DBN.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DBN] */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBN invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DBN
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new MateDontSharePermissionPresenter(permissionItemParams, params);
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$12, reason: invalid class name */
    public /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function0<C2255581DAb> {
        public static final AnonymousClass12 INSTANCE = new AnonymousClass12();

        public AnonymousClass12() {
            super(0, C2255581DAb.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DAb] */
        @Override // kotlin.jvm.functions.Function0
        public final C2255581DAb invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DAb
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new C1DAW(permissionItemParams, params) { // from class: X.1DAT
                        public final C1DAG LJII;

                        @Override // X.C1DAW
                        public final C1DAJ LJIIIIZZ() {
                            return this.LJII;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:50:0x011b  */
                        @Override // X.C1DAW
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJIIJJI() {
                            /*
                                Method dump skipped, instructions count: 287
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1DAT.LJIIJJI():void");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.1DAG] */
                        {
                            super(permissionItemParams, params);
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                            this.LJII = new C1DAI(permissionItemParams, params) { // from class: X.1DAG
                                @Override // X.C1DAI
                                public final String LJFF() {
                                    String str;
                                    StringBuilder sb = new StringBuilder();
                                    Map<String, String> map = AnonymousClass1165.LIZ;
                                    if (this.LIZ.isMoment()) {
                                        str = "mate_moment";
                                    } else {
                                        str = "mate";
                                    }
                                    String strLIZ = AnonymousClass1165.LIZ(str);
                                    if (strLIZ != null && strLIZ.length() != 0) {
                                        sb.append(strLIZ);
                                    } else {
                                        sb.append(LIZJ(R.string.__res_0x7f116bbe));
                                    }
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    return string;
                                }

                                @Override // X.C1DAI
                                public final void LJII(String title) {
                                    String string;
                                    Intrinsics.checkNotNullParameter(title, "title");
                                    View view = this.LIZJ;
                                    if (view != null) {
                                        Context context = this.LIZLLL;
                                        if (context != null) {
                                            string = context.getString(R.string.__res_0x7f116bbf);
                                        } else {
                                            string = null;
                                        }
                                        view.setContentDescription(string);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(permissionItemParams, params);
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                                }
                            };
                        }
                    };
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$13, reason: invalid class name */
    public /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function0<C2255631DAg> {
        public static final AnonymousClass13 INSTANCE = new AnonymousClass13();

        public AnonymousClass13() {
            super(0, C2255631DAg.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DAg] */
        @Override // kotlin.jvm.functions.Function0
        public final C2255631DAg invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DAg
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new C1DAW(permissionItemParams, params) { // from class: X.1DAS
                        public final C1DAK LJII;

                        @Override // X.C1DAW
                        public final C1DAJ LJIIIIZZ() {
                            return this.LJII;
                        }

                        @Override // X.C1DAW
                        public final void LJIIJJI() {
                            String str;
                            super.LJIIJJI();
                            Activity topActivity = ActivityStack.getTopActivity();
                            if (topActivity == null) {
                                return;
                            }
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, "//privacy/setting");
                            smartRouteBuildRoute.withParam("highlight_id", "not_friend_see_some_story");
                            if (this.LIZ.isPublishScene()) {
                                str = "video_post_page";
                            } else {
                                str = "revisit";
                            }
                            smartRouteBuildRoute.withParam("previous_page", str);
                            smartRouteBuildRoute.open();
                            LIZLLL();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.1DAK] */
                        {
                            super(permissionItemParams, params);
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                            this.LJII = new C1DAI(permissionItemParams, params) { // from class: X.1DAK
                                @Override // X.C1DAI
                                public final boolean LJIIIZ() {
                                    return true;
                                }

                                @Override // X.C1DAI
                                public final String LJFF() {
                                    StringBuilder sb = new StringBuilder();
                                    BrandService brandService = BrandService.INSTANCE;
                                    String strLIZ = AnonymousClass1165.LIZ("story_settings");
                                    if (strLIZ == null) {
                                        strLIZ = LIZJ(R.string.__res_0x7f1184c6);
                                    }
                                    sb.append(brandService.getString(strLIZ));
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    return string;
                                }

                                @Override // X.C1DAI
                                public final void LJII(String title) {
                                    String string;
                                    Intrinsics.checkNotNullParameter(title, "title");
                                    View view = this.LIZJ;
                                    if (view != null) {
                                        Context context = this.LIZLLL;
                                        if (context != null) {
                                            string = context.getString(R.string.__res_0x7f116bbf);
                                        } else {
                                            string = null;
                                        }
                                        view.setContentDescription(string);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(permissionItemParams, params);
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                                }
                            };
                        }
                    };
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<C2255611DAe> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0, C2255611DAe.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DAe] */
        @Override // kotlin.jvm.functions.Function0
        public final C2255611DAe invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DAe
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new CommonVisiblePermissionItemPresenter(permissionItemParams, params) { // from class: X.1DAZ
                        public final C1DAM LJII;

                        @Override // X.C1DAW
                        public final C1DAJ LJIIIIZZ() {
                            return this.LJII;
                        }

                        @Override // X.C1DAW
                        public final void LJIIJJI() {
                            super.LJIIJJI();
                            C1300700jqL c1300700jqLLJI = LJI();
                            if (c1300700jqLLJI != null) {
                                c1300700jqLLJI.Yk1(this.LIZIZ.LIZIZ.getValue());
                            }
                            LIZLLL();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.1DAM] */
                        {
                            super(permissionItemParams, params);
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                            this.LJII = new C1DAI(permissionItemParams, params) { // from class: X.1DAM
                                @Override // X.C1DAI
                                public final String LJFF() {
                                    StringBuilder sb = new StringBuilder();
                                    String strLIZ = AnonymousClass1165.LIZ("private");
                                    if (strLIZ != null && strLIZ.length() != 0) {
                                        sb.append(strLIZ);
                                    } else {
                                        sb.append(LIZJ(R.string.__res_0x7f116c9e));
                                        sb.append(" · ");
                                        sb.append(LIZJ(R.string.__res_0x7f116c1f));
                                    }
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    return string;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(permissionItemParams, params);
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                                }
                            };
                        }
                    };
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<C2255591DAc> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(0, C2255591DAc.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DAc] */
        @Override // kotlin.jvm.functions.Function0
        public final C2255591DAc invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DAc
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new CommonVisiblePermissionItemPresenter(permissionItemParams, params) { // from class: X.1DAX
                        public final C1DAE LJII;

                        @Override // X.C1DAW
                        public final C1DAJ LJIIIIZZ() {
                            return this.LJII;
                        }

                        @Override // X.C1DAW
                        public final void LJIIJJI() {
                            super.LJIIJJI();
                            C1300700jqL c1300700jqLLJI = LJI();
                            if (c1300700jqLLJI != null) {
                                c1300700jqLLJI.Yk1(this.LIZIZ.LIZIZ.getValue());
                            }
                            LIZLLL();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.1DAE] */
                        {
                            super(permissionItemParams, params);
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                            this.LJII = new C1DAI(permissionItemParams, params) { // from class: X.1DAE
                                @Override // X.C1DAI
                                public final String LJFF() {
                                    StringBuilder sb = new StringBuilder();
                                    String strLIZ = AnonymousClass1165.LIZ("friends");
                                    if (strLIZ != null && strLIZ.length() != 0) {
                                        sb.append(strLIZ);
                                    } else {
                                        sb.append(C01MV.LIZ());
                                    }
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    return string;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(permissionItemParams, params);
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                                }
                            };
                        }
                    };
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<C1DBL> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(0, C1DBL.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DBL] */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBL invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DBL
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new ExcludePermissionPresenter(permissionItemParams, params);
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<C1DBO> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(0, C1DBO.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DBO] */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBO invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DBO
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new PartSeePermissionPresenter(permissionItemParams, params);
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$6, reason: invalid class name */
    public /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function0<C1DBK> {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(0, C1DBK.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DBK] */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBK invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DBK
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new CloseFriendsPermissionPresenter(permissionItemParams, params);
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$7, reason: invalid class name */
    public /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function0<C1DBM> {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        public AnonymousClass7() {
            super(0, C1DBM.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.1DBM] */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBM invoke() {
            return new InterfaceC2255701DAn() { // from class: X.1DBM
                @Override // X.InterfaceC2255701DAn
                public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                    return new FriendsDontSharePermissionPresenter(permissionItemParams, params);
                }
            };
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$8, reason: invalid class name */
    public /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements Function0<C1DBJ> {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        public AnonymousClass8() {
            super(0, C1DBJ.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBJ invoke() {
            return new C1DBJ();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.privacy.permissionpanel.items.PermissionItemFactory$9, reason: invalid class name */
    public /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function0<C1DBJ> {
        public static final AnonymousClass9 INSTANCE = new AnonymousClass9();

        public AnonymousClass9() {
            super(0, C1DBJ.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C1DBJ invoke() {
            return new C1DBJ();
        }
    }

    static {
        LIZ(PermissionItemType.PUBLIC, AnonymousClass1.INSTANCE);
        LIZ(PermissionItemType.PRIVATE, AnonymousClass2.INSTANCE);
        LIZ(PermissionItemType.FRIEND, AnonymousClass3.INSTANCE);
        LIZ(PermissionItemType.EXCLUDE, AnonymousClass4.INSTANCE);
        LIZ(PermissionItemType.PART_SEE, AnonymousClass5.INSTANCE);
        LIZ(PermissionItemType.CLOSE_FRIENDS, AnonymousClass6.INSTANCE);
        LIZ(PermissionItemType.FRIEND_AND_DONT_SHARE, AnonymousClass7.INSTANCE);
        LIZ(PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS, AnonymousClass8.INSTANCE);
        LIZ(PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS, AnonymousClass9.INSTANCE);
        LIZ(PermissionItemType.MATE, AnonymousClass10.INSTANCE);
        LIZ(PermissionItemType.MATE_AND_DONT_SHARE, AnonymousClass11.INSTANCE);
        LIZ(PermissionItemType.ADVANCE_SETTINGS, AnonymousClass12.INSTANCE);
        LIZ(PermissionItemType.STORY_SETTINGS, AnonymousClass13.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(PermissionItemType type, Function0 creator) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(creator, "creator");
        LIZIZ.put(type, creator.invoke());
    }
}
