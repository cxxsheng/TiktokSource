package com.ss.android.ugc.aweme.base.ui;

import X.C03CV;
import X.C03XB;
import X.C041H;
import X.C05I1;
import X.C0UY4;
import X.C0W61;
import X.C0XNL;
import X.C0YA1;
import X.C1318760kJT;
import X.C1333820khl;
import X.C19423210s7;
import X.C1D39;
import X.C1D3C;
import X.C21621719cq;
import X.C21629519e6;
import X.C2253641D2p;
import X.C2253651D2q;
import X.C2253661D2r;
import X.C2401111IsM;
import X.C419901dS;
import X.C552450Leq;
import X.C784120Uid;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLabelModel;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailBackupEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class TagLayout extends LinearLayout {
    public static final HashSet<String> n = new HashSet<>();
    public static final C0YA1 o = new C0YA1(20);
    public static final int p = UnitUtils.dp2px(5.0d);
    public final Context a;
    public String b;
    public FeedParam c;
    public Aweme d;
    public View e;
    public C05I1 f;
    public C041H g;
    public String h;
    public C1318760kJT i;
    public C2253661D2r j;
    public VideoItemParams k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final IFamiliarRecommendTagHandler f8670m;

    private C0YA1 getUrlTagParam() {
        return new C0YA1(20);
    }

    private int getPageType() {
        FeedParam feedParam = this.c;
        if (feedParam == null) {
            return -1;
        }
        return feedParam.getPageType();
    }

    private RemoteImageView getPrivateTag() {
        RemoteImageView remoteImageViewLJI = LJI(1);
        if (remoteImageViewLJI == null) {
            RemoteImageView remoteImageViewLJI2 = LJI(11);
            if (remoteImageViewLJI2 == null) {
                return LJI(14);
            }
            return remoteImageViewLJI2;
        }
        return remoteImageViewLJI;
    }

    public final void LIZIZ() {
        RemoteImageView privateTag = getPrivateTag();
        if (privateTag == null) {
            return;
        }
        privateTag.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, privateTag);
        if (getChildCount() <= 0) {
            LJIIIIZZ(false);
        }
    }

    private String getRelationLabelTag() {
        RelationDynamicLabel relationDynamicLabelLJII = LJII(this.d);
        if (relationDynamicLabelLJII != null && relationDynamicLabelLJII.isValid() && this.e != null) {
            int type = relationDynamicLabelLJII.getType();
            if (type != 0) {
                if (type != 5) {
                    if (type != 22) {
                        if (type != 40 && type != 100000) {
                            return "";
                        }
                        String str = relationDynamicLabelLJII.labelTag;
                        if (TextUtils.isEmpty(str)) {
                            return "";
                        }
                        return str;
                    }
                    return "content_tag";
                }
                return "relation_tag";
            }
            return "identity_tag";
        }
        return "";
    }

    public int getRelationLabelTypeIfShown() {
        boolean z;
        RelationDynamicLabel relationDynamicLabelLJII;
        View view;
        RelationDynamicLabel relationDynamicLabelLJII2 = LJII(this.d);
        if (relationDynamicLabelLJII2 != null && relationDynamicLabelLJII2.isValid() && (view = this.e) != null && view.isShown()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (relationDynamicLabelLJII = LJII(this.d)) == null || !relationDynamicLabelLJII.isValid()) {
            return -1;
        }
        return relationDynamicLabelLJII.getType();
    }

    public final void LJIILL() {
        Aweme aweme = this.d;
        if (aweme != null && aweme.getRelationLabel() != null && this.k != null) {
            RelationService relationService = RelationService.INSTANCE;
            if (relationService.abService().LJIJ(this.b) && this.d.getRelationLabel().getType() == 5 && !relationService.feedService().LJIILJJIL(new C19423210s7(this.d, this.b, this.k.LJJ(), relationService.feedService().LJIJI(this.k.fragment, this.d)))) {
                this.h = "";
                setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                Aweme awemeM838clone = this.d.m838clone();
                if (awemeM838clone.getRelationLabel() != null) {
                    awemeM838clone.getRelationLabel().setLabelInfo("");
                }
                C21621719cq.LJJIIZ(getPageType(), this.d);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getRelationLabelType() {
        /*
            r4 = this;
            java.lang.String r1 = r4.b
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L89
            java.lang.String r3 = "fresh_relation_label"
        Lc:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.d
            com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r2 = r4.LJII(r0)
            if (r2 == 0) goto L30
            boolean r0 = r2.isValid()
            if (r0 == 0) goto L28
            android.view.View r0 = r4.e
            if (r0 == 0) goto L28
            int r1 = r2.getType()
            r0 = 22
            if (r1 != r0) goto L31
            java.lang.String r3 = "like"
        L28:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L30
        L2e:
            java.lang.String r3 = r2.labelType
        L30:
            return r3
        L31:
            int r0 = r2.getType()
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.d
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            boolean r0 = X.C10W6.LJIIJ(r0)
            if (r0 == 0) goto L46
            java.lang.String r3 = "friend"
            goto L28
        L46:
            int r1 = r2.getType()
            r0 = 25
            if (r1 != r0) goto L55
            java.lang.String r3 = java.lang.String.valueOf(r0)
        L52:
            if (r3 == 0) goto L2e
            goto L28
        L55:
            int r1 = r2.getType()
            r0 = 43
            if (r1 != r0) goto L60
            java.lang.String r3 = "ecom_buy"
            goto L28
        L60:
            int r1 = r2.getType()
            r0 = 44
            if (r1 != r0) goto L6b
            java.lang.String r3 = "ecom_frequent_buy"
            goto L28
        L6b:
            int r1 = r2.getType()
            r0 = 100000(0x186a0, float:1.4013E-40)
            if (r1 != r0) goto L7e
            java.lang.String r1 = r2.labelType
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L28
            r3 = r1
            goto L52
        L7e:
            int r1 = r2.getType()
            r0 = 40
            if (r1 != r0) goto L28
            java.lang.String r3 = r2.labelType
            goto L52
        L89:
            java.lang.String r3 = ""
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.TagLayout.getRelationLabelType():java.lang.String");
    }

    public void setAweme(Aweme aweme) {
        this.d = aweme;
    }

    public void setDataCenter(C1318760kJT c1318760kJT) {
        this.i = c1318760kJT;
    }

    public void setEnableReverseExp(boolean z) {
        this.l = z;
    }

    public void setEventType(String str) {
        this.b = str;
    }

    public void setFeedParam(FeedParam feedParam) {
        this.c = feedParam;
    }

    public final RelationDynamicLabel LJII(Aweme aweme) {
        if (aweme != null) {
            return C21621719cq.LJFF(getPageType(), aweme);
        }
        return null;
    }

    public void setBusinessManager(C2253661D2r c2253661D2r) {
        if (c2253661D2r != null) {
            this.j = c2253661D2r;
        } else {
            this.j = new C2253661D2r();
        }
    }

    public void setVideoItemParams(VideoItemParams videoItemParams) {
        this.k = videoItemParams;
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = this.f8670m;
        if (iFamiliarRecommendTagHandler != null) {
            iFamiliarRecommendTagHandler.LIZIZ(videoItemParams);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        LJIIIIZZ(z);
    }

    public final void LJIIIIZZ(boolean z) {
        C1318760kJT c1318760kJT = this.i;
        if (c1318760kJT != null) {
            Boolean bool = (Boolean) c1318760kJT.get("video_tag_show_or_hide");
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            this.i.bl1(Boolean.valueOf(z), "video_tag_show_or_hide");
        }
    }

    public final void LJIILLIIL(String str) {
        String tabName;
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = this.f8670m;
        if (iFamiliarRecommendTagHandler != null) {
            Aweme aweme = this.d;
            String str2 = this.b;
            FeedParam feedParam = this.c;
            if (feedParam != null) {
                tabName = feedParam.getTabName();
            } else {
                tabName = "";
            }
            iFamiliarRecommendTagHandler.LJI(aweme, str2, tabName, str);
        }
    }

    public final RemoteImageView LJI(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RemoteImageView) && i == ((Integer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag()).intValue()) {
                return (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.tag5", "com_ss_android_ugc_aweme_base_ui_TagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void setPermissionIcon(C552450Leq c552450Leq) {
        PermissionStatus permissionStatus;
        PermissionStatus permissionStatus2 = PermissionStatus.DEFAULT;
        if (C0W61.LIZIZ.LIZJ(this.d)) {
            permissionStatus = PermissionStatus.FRIEND_VISIBLE;
        } else if (PrivacyPermissionService.LIZIZ.LJJIJIL(this.d)) {
            permissionStatus = PermissionStatus.CLOSE_FRIEND;
        } else {
            permissionStatus = permissionStatus2;
        }
        if (permissionStatus != permissionStatus2) {
            if (permissionStatus == PermissionStatus.FRIEND_VISIBLE) {
                c552450Leq.LIZIZ(Boolean.TRUE, Integer.valueOf(R.drawable.__res_0x7f082fc7));
                return;
            } else {
                if (permissionStatus != PermissionStatus.CLOSE_FRIEND) {
                    return;
                }
                if (PrivacyPermissionService.LIZIZ.LJIIJ()) {
                    c552450Leq.LIZIZ(Boolean.TRUE, Integer.valueOf(R.drawable.__res_0x7f082fc7));
                    return;
                } else {
                    c552450Leq.LIZIZ(Boolean.FALSE, Integer.valueOf(R.drawable.__res_0x7f082fa2));
                    return;
                }
            }
        }
        c552450Leq.LIZIZ(null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.Boolean r4) {
        /*
            r3 = this;
            android.view.View r0 = r3.e
            if (r0 == 0) goto L7
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r3, r0)
        L7:
            X.05I1 r0 = r3.f
            r2 = 0
            if (r0 == 0) goto L11
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r3, r0)
            r3.f = r2
        L11:
            com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler r0 = r3.f8670m
            if (r0 == 0) goto L20
            boolean r0 = r4.booleanValue()
            if (r0 != 0) goto L20
            com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler r0 = r3.f8670m
            r0.LJII()
        L20:
            X.041H r0 = r3.g
            if (r0 == 0) goto L29
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r3, r0)
            r3.g = r2
        L29:
            r1 = 0
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r3, r1)
            boolean r0 = r0 instanceof X.InterfaceC687070QqU
            if (r0 == 0) goto L45
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L42
            X.0UY4 r0 = com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig.LIZ
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.k
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig.LIZ(r0)
            if (r0 != 0) goto L45
        L42:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(r3, r1)
        L45:
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L56
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r3, r1)
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.ui.RemoteImageView
            if (r0 == 0) goto L56
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(r3, r1)
        L56:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.TagLayout.LJIIJ(java.lang.Boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(C1D3C c1d3c) {
        String tabName;
        View view;
        String str;
        C041H c041h;
        long j;
        boolean z;
        String str2;
        String str3;
        List<IMShareRecordStruct> list;
        C2253661D2r c2253661D2r;
        RelationDynamicLabel relationDynamicLabel;
        ITagBusiness iTagBusiness;
        View view2 = this.e;
        int count = 0;
        if (view2 != null && view2.isShown() && (c2253661D2r = this.j) != null) {
            Object tag = view2.getTag(R.id.erb);
            if ((tag instanceof RelationDynamicLabel) && (relationDynamicLabel = (RelationDynamicLabel) tag) != null) {
                int type = relationDynamicLabel.getType();
                Aweme aweme = this.d;
                String str4 = this.b;
                Map<Integer, ? extends ITagBusiness> map = c2253661D2r.LIZIZ;
                if (map != null && map.containsKey(Integer.valueOf(type))) {
                    Map<Integer, ? extends ITagBusiness> map2 = c2253661D2r.LIZIZ;
                    if (map2 != null && (iTagBusiness = map2.get(Integer.valueOf(type))) != null) {
                        iTagBusiness.LIZ(new C03XB(aweme, str4, null));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notifyTagShow >>> type: ");
                    sb.append(type);
                    ALog.i("TagBusinessesManager", StringBuilderCache.release(sb));
                }
                Aweme aweme2 = this.d;
                if (aweme2 != null) {
                    int type2 = relationDynamicLabel.getType();
                    C2253651D2q c2253651D2q = c1d3c.LIZ;
                    ((FeedItemFragmentVM) c2253651D2q.a.vmOfFragment(FeedItemFragmentVM.class, c2253651D2q.k.feedItemFragment)).y4.postValue(new Object(aweme2, Integer.valueOf(type2)) { // from class: X.02yh
                        public final Aweme LIZ;
                        public final Integer LIZIZ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C806402yh)) {
                                return false;
                            }
                            C806402yh c806402yh = (C806402yh) obj;
                            return Intrinsics.areEqual(this.LIZ, c806402yh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c806402yh.LIZIZ);
                        }

                        public final int hashCode() {
                            Aweme aweme3 = this.LIZ;
                            int iHashCode = (aweme3 == null ? 0 : aweme3.hashCode()) * 31;
                            Integer num = this.LIZIZ;
                            return iHashCode + (num != null ? num.hashCode() : 0);
                        }

                        public final String toString() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OnTagShowData(aweme=");
                            sb2.append(this.LIZ);
                            sb2.append(", type=");
                            sb2.append(this.LIZIZ);
                            sb2.append(')');
                            return StringBuilderCache.release(sb2);
                        }

                        {
                            this.LIZ = aweme2;
                            this.LIZIZ = num;
                        }
                    });
                }
            }
        }
        if (IMProxy.get().getExperimentService().LJIIIIZZ(this.d, this.b, null, false, false) && (c041h = this.g) != null && c041h.isShown()) {
            IMShareStruct iMShareStruct = this.d.imShare;
            if (iMShareStruct != null && (list = iMShareStruct.shareRecords) != null && list.get(0) != null) {
                j = this.d.imShare.shareRecords.get(0).fromUid;
                str2 = this.d.imShare.shareRecords.get(0).convId;
                String strValueOf = String.valueOf(this.d.imShare.shareRecords.get(0).convShortId);
                if (str2 != null && str2.equals(strValueOf)) {
                    z = true;
                } else {
                    z = false;
                }
                IMShareRecordStruct iMShareRecordStruct = this.d.imShare.shareRecords.get(0);
                String str5 = iMShareRecordStruct.convId;
                if (str5 != null) {
                    str5.equals(String.valueOf(iMShareRecordStruct.convShortId));
                }
            } else {
                j = 0;
                z = false;
                str2 = "";
            }
            String str6 = "" + j;
            if (z) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
            eventMapBuilderNewBuilder.appendParam("group_id", this.d.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", this.d.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("chat_type", str3);
            eventMapBuilderNewBuilder.appendParam("conversation_id", str2);
            eventMapBuilderNewBuilder.appendParam("from_user_id", str6);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_share_anchor_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.TagLayout", "com.ss.android.ugc.aweme.base.ui.TagLayout", "onPageSelected", "(Lcom/ss/android/ugc/aweme/base/ui/ITagLayoutListener;)V", "0");
        }
        LJIILL();
        RelationDynamicLabel relationDynamicLabelLJII = LJII(this.d);
        if (relationDynamicLabelLJII != null) {
            if (relationDynamicLabelLJII.isValid() && (view = this.e) != null && view.isShown()) {
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("show");
                mobClickObtain.setLabelName("like_banner");
                mobClickObtain.setValue(this.d.getAid());
                mobClickObtain.setExtValueString(AccountProxyService.userService().getCurUserId());
                MobClickHelper.onEvent(mobClickObtain);
                String relationLabelTag = getRelationLabelTag();
                String relationLabelType = getRelationLabelType();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", this.b);
                eventMapBuilderNewBuilder2.appendParam("group_id", this.d.getAid());
                eventMapBuilderNewBuilder2.appendParam("author_id", this.d.getAuthorUid());
                eventMapBuilderNewBuilder2.appendParam("label_tag", relationLabelTag);
                eventMapBuilderNewBuilder2.appendParam("label_type", relationLabelType);
                if (TextUtils.equals(this.b, "homepage_fresh")) {
                    eventMapBuilderNewBuilder2.appendParam("display", "full");
                    eventMapBuilderNewBuilder2.appendParam("relation_label", relationDynamicLabelLJII.getTabText());
                }
                if (relationDynamicLabelLJII.getType() == 43 || relationDynamicLabelLJII.getType() == 44) {
                    eventMapBuilderNewBuilder2.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.base.ui.TagLayout", "com.ss.android.ugc.aweme.base.ui.TagLayout", "onPageSelected", "(Lcom/ss/android/ugc/aweme/base/ui/ITagLayoutListener;)V", "0");
                Aweme aweme3 = this.d;
                String labelInfo = relationDynamicLabelLJII.getLabelInfo();
                if ((labelInfo != null && labelInfo.equals(getResources().getString(R.string.__res_0x7f110eb6))) || relationDynamicLabelLJII.getType() == 98) {
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    if (C21629519e6.LJJJJLL(aweme3)) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder3.appendParam("show_scene_type", str);
                    eventMapBuilderNewBuilder3.appendParam("relation_tag", aweme3.getAuthor().getFollowStatus());
                    eventMapBuilderNewBuilder3.appendParam("relation_label", labelInfo);
                    eventMapBuilderNewBuilder3.appendParam("group_id", aweme3.getAid());
                    eventMapBuilderNewBuilder3.appendParam("label_type", "social");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("item_label_show", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.base.ui.TagLayout", "com.ss.android.ugc.aweme.base.ui.TagLayout", "mobItemLabelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/RelationDynamicLabel;)V", "0");
                }
                if (RelationLabelHelper.LIZ(relationDynamicLabelLJII) && (TextUtils.equals(this.b, "homepage_fresh") || TextUtils.equals(this.b, "homepage_hot"))) {
                    int i = 1 ^ (TextUtils.isEmpty(relationDynamicLabelLJII.getSchema()) ? 1 : 0);
                    EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder4.appendParam("enter_from", this.b);
                    eventMapBuilderNewBuilder4.appendParam("is_click_enable", i);
                    if (TextUtils.equals(this.b, "homepage_fresh")) {
                        eventMapBuilderNewBuilder4.appendParam("display", C2401111IsM.LIZIZ.LLJILJILJ());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_local_label", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.base.ui.TagLayout", "com.ss.android.ugc.aweme.base.ui.TagLayout", "onPageSelected", "(Lcom/ss/android/ugc/aweme/base/ui/ITagLayoutListener;)V", "0");
                }
            }
            if (relationDynamicLabelLJII.getType() == 104) {
                if (this.d.getRelationLabel() != null) {
                    count = this.d.getRelationLabel().getCount();
                }
                C03CV.LIZIZ.LIZ(this.d, Integer.valueOf(count), this.b, "visit_list", "show");
            }
        }
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler = this.f8670m;
        if (iFamiliarRecommendTagHandler != null) {
            iFamiliarRecommendTagHandler.onPageSelected();
            IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler2 = this.f8670m;
            Aweme aweme4 = this.d;
            String str7 = this.b;
            if (str7 == null) {
                str7 = "";
            }
            FeedParam feedParam = this.c;
            if (feedParam == null) {
                tabName = "";
            } else {
                tabName = feedParam.getTabName();
            }
            iFamiliarRecommendTagHandler2.LJFF(aweme4, str7, tabName);
        }
        LJIILLIIL("");
    }

    public TagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.j = new C2253661D2r();
        this.l = false;
        this.a = context;
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandlerLJIL = C2253641D2p.LIZIZ.LJIL(context, this);
        this.f8670m = iFamiliarRecommendTagHandlerLJIL;
        iFamiliarRecommendTagHandlerLJIL.LIZJ(new C1D39(this));
    }

    public final void LJ(Aweme aweme, List<AwemeLabelModel> list) {
        int i;
        this.d = aweme;
        LJIIJ(Boolean.FALSE);
        LJIILIIL(list, getUrlTagParam());
        if (getChildCount() <= 0) {
            i = 8;
        } else {
            i = 0;
        }
        setVisibility(i);
    }

    public final void LJIIJJI(int i, int i2) {
        if (i < i2) {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3));
            }
        }
    }

    public final boolean LJIILJJIL(TagReverseType tagReverseType, Object obj) {
        if (this.l) {
            C784120Uid c784120Uid = TagReverseConfig.LIZ;
            if (TagReverseConfig.LIZ(tagReverseType, obj, this.b, this.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIL(TextView textView, AwemeTextLabelModel awemeTextLabelModel) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (textView != null) {
            textView.setTag(R.id._2w_res_0x7f0a04d7, Long.valueOf(MathKt__MathJVMKt.roundToLong(awemeTextLabelModel.getShowSeconds() * 1000)));
        }
        textView.setTag(Integer.valueOf(awemeTextLabelModel.getLabelType()));
        textView.setText(awemeTextLabelModel.getLabelName());
        textView.setTextSize(0, UnitUtils.dp2px(13.0d));
        String textColor = awemeTextLabelModel.getTextColor();
        if (!TextUtils.isEmpty(textColor)) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.tag5", "pacolsaf2", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        textView.setGravity(16);
        String bgColor = awemeTextLabelModel.getBgColor();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0601f4);
        if (!TextUtils.isEmpty(bgColor)) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.tag5", "pacolsaf2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        textView.setBackgroundDrawable(ViewUtils.LIZIZ(UnitUtils.dp2px(4.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        int i = p;
        textView.setPadding(i, 0, i, 0);
        textView.setSingleLine();
        textView.setVisibility(0);
    }

    public static void LIZ(TagLayout tagLayout, RelationDynamicLabel relationDynamicLabel) {
        String strOptString;
        RelationDynamicLabel relationDynamicLabel2;
        C2253661D2r c2253661D2r;
        Map<Integer, ? extends ITagBusiness> map;
        Map<Integer, ? extends ITagBusiness> map2;
        ITagBusiness iTagBusiness;
        View view = tagLayout.e;
        if (view != null) {
            Object tag = view.getTag(R.id.erb);
            if ((tag instanceof RelationDynamicLabel) && (relationDynamicLabel2 = (RelationDynamicLabel) tag) != null && (c2253661D2r = tagLayout.j) != null) {
                int type = relationDynamicLabel2.getType();
                Aweme aweme = tagLayout.d;
                String str = tagLayout.b;
                if (aweme != null && (map = c2253661D2r.LIZIZ) != null && map.containsKey(Integer.valueOf(type)) && (map2 = c2253661D2r.LIZIZ) != null && (iTagBusiness = map2.get(Integer.valueOf(type))) != null && iTagBusiness.LIZIZ(new C03XB(aweme, str, c2253661D2r.LIZ))) {
                    return;
                }
            }
        }
        if (!TextUtils.isEmpty(relationDynamicLabel.getSchema())) {
            SmartRouter.buildRoute(tagLayout.a, relationDynamicLabel.getSchema()).open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", tagLayout.b);
            if (TextUtils.equals(tagLayout.b, "homepage_fresh")) {
                eventMapBuilderNewBuilder.appendParam("display", C2401111IsM.LIZIZ.LLJILJILJ());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_local_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.TagLayout", "com.ss.android.ugc.aweme.base.ui.TagLayout", "lambda$addExtraTextViews$0", "(Lcom/ss/android/ugc/aweme/feed/model/RelationDynamicLabel;Landroid/view/View;)V", "0");
            return;
        }
        if (relationDynamicLabel.getType() != 5 && !TextUtils.isEmpty(relationDynamicLabel.getUserId())) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(tagLayout.getContext(), "aweme://user/profile/");
            smartRouteBuildRoute.withParam("uid", relationDynamicLabel.getUserId());
            smartRouteBuildRoute.withParam("sec_user_id", tagLayout.d.getAuthor().getSecUid());
            smartRouteBuildRoute.withParam("enter_from", "like_banner");
            smartRouteBuildRoute.open();
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("click");
            mobClickObtain.setLabelName("like_banner");
            mobClickObtain.setValue(tagLayout.d.getAid());
            mobClickObtain.setExtValueString(AccountProxyService.userService().getCurUserId());
            MobClickHelper.onEvent(mobClickObtain);
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("enter_detail");
            mobClickObtain2.setLabelName("personal_homepage");
            mobClickObtain2.setValue(relationDynamicLabel.getUserId());
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("group_id", tagLayout.d.getAid());
            eventJsonBuilderNewBuilder.addValuePair("enter_type", "normal_way");
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(0, tagLayout.d);
            if (jSONObjectLIZ != null) {
                strOptString = jSONObjectLIZ.optString("request_id");
            } else {
                strOptString = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("request_id", strOptString);
            eventJsonBuilderNewBuilder.addValuePair("enter_from", "homepage_hot");
            eventJsonBuilderNewBuilder.addValuePair("enter_method", "click_like_banner");
            mobClickObtain2.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain2);
            EnterPersonalDetailBackupEvent enterPersonalDetailBackupEvent = new EnterPersonalDetailBackupEvent();
            enterPersonalDetailBackupEvent.LJIJJLI = tagLayout.d.getAid();
            enterPersonalDetailBackupEvent.LIZJ = "personal_homepage";
            enterPersonalDetailBackupEvent.LJIJJ = tagLayout.d.getAuthorUid();
            enterPersonalDetailBackupEvent.LJIL = "homepage_hot";
            enterPersonalDetailBackupEvent.post();
        }
        if (relationDynamicLabel.getType() != 5) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", tagLayout.b);
        eventMapBuilderNewBuilder2.appendParam("group_id", tagLayout.d.getAid());
        eventMapBuilderNewBuilder2.appendParam("author_id", tagLayout.d.getAuthorUid());
        eventMapBuilderNewBuilder2.appendParam("label_tag", tagLayout.getRelationLabelTag());
        eventMapBuilderNewBuilder2.appendParam("label_type", tagLayout.getRelationLabelType());
        if (TextUtils.equals(tagLayout.b, "homepage_fresh")) {
            eventMapBuilderNewBuilder2.appendParam("display", "full");
            eventMapBuilderNewBuilder2.appendParam("relation_label", relationDynamicLabel.getTabText());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_label", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.base.ui.TagLayout", "com.ss.android.ugc.aweme.base.ui.TagLayout", "lambda$addExtraTextViews$0", "(Lcom/ss/android/ugc/aweme/feed/model/RelationDynamicLabel;Landroid/view/View;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r14, X.C0YA1 r15) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.TagLayout.LJIILIIL(java.util.List, X.0YA1):void");
    }

    public final void LIZLLL(Aweme aweme, List<AwemeLabelModel> list, C0YA1 c0ya1) {
        this.d = aweme;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                }
                if (list.get(i).getLabelType() != 100) {
                    arrayList.add(list.get(i));
                    break;
                }
                i++;
            }
        }
        LIZJ(aweme, arrayList, c0ya1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C0UY4 c0uy4 = DailyWeeklyAndRecommendGuideTagShowConfig.LIZ;
        if (DailyWeeklyAndRecommendGuideTagShowConfig.LIZ(this.k)) {
            if ("friend_recommend_guide_tag".equals(view.getTag())) {
                return;
            }
        } else {
            if (view != null) {
            }
            super.addView(view, i, layoutParams);
        }
        if (getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        super.addView(view, i, layoutParams);
    }

    public final void LIZJ(Aweme aweme, List<AwemeLabelModel> list, C0YA1 c0ya1) {
        this.d = aweme;
        LJIIJ(Boolean.FALSE);
        int i = 0;
        if (aweme.getTextVideoLabels() != null && aweme.getTextVideoLabels().size() > 0) {
            if (aweme.getTextVideoLabels() != null && !LJIILJJIL(TagReverseType.TAG_REVERSE_ID, "video_text")) {
                LJIIJJI(aweme.getTextVideoLabels().size(), getChildCount());
                for (int i2 = 0; i2 < aweme.getTextVideoLabels().size(); i2++) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) UIUtils.dip2Px(this.a, c0ya1.LIZ));
                    if (i2 == 0) {
                        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.a, 0.0f);
                    } else {
                        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.a, 7);
                    }
                    layoutParams.rightMargin = (int) UIUtils.dip2Px(this.a, 100.0f);
                    AwemeTextLabelModel awemeTextLabelModel = aweme.getTextVideoLabels().get(i2);
                    if (awemeTextLabelModel != null && !C419901dS.LIZIZ(TagReverseType.TEXT_VIDEO_LABEL, Integer.valueOf(awemeTextLabelModel.getLabelType()), this.b, aweme)) {
                        C1333820khl.LIZ(Integer.valueOf(awemeTextLabelModel.getLabelType()), "video_text_report");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                            TextView dmtTextView = new DmtTextView(getContext());
                            addView(dmtTextView, -1, layoutParams);
                            LJIIL(dmtTextView, awemeTextLabelModel);
                        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                            LJIIL((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2), awemeTextLabelModel);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            TextView dmtTextView2 = new DmtTextView(getContext());
                            addView(dmtTextView2, i2, layoutParams);
                            LJIIL(dmtTextView2, awemeTextLabelModel);
                        }
                    }
                }
            } else {
                LJIIJJI(0, getChildCount());
            }
        } else {
            LJIILIIL(list, c0ya1);
        }
        if (getChildCount() <= 0) {
            i = 8;
        }
        setVisibility(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0195  */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, android.view.ViewGroup, com.ss.android.ugc.aweme.base.ui.TagLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r19, java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r20, X.C0YA1 r21) {
        /*
            Method dump skipped, instructions count: 1572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.TagLayout.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, X.0YA1):void");
    }
}
