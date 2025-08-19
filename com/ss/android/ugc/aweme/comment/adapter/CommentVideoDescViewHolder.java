package com.ss.android.ugc.aweme.comment.adapter;

import X.AbstractC1043860dA5;
import X.C085A;
import X.C0XNL;
import X.C1039670d3K;
import X.C1041280d5v;
import X.C1042140d7J;
import X.C1043750d9u;
import X.C1050820dLJ;
import X.C1053220dPB;
import X.C1065250dia;
import X.C1066980dlN;
import X.C1068710doA;
import X.C10W6;
import X.C1225360hsp;
import X.C19U4;
import X.C21588319Ty;
import X.C21629519e6;
import X.C2278108pU;
import X.C23640097z;
import X.C644350P9a;
import X.C846490X2m;
import X.InterfaceC1051350dMA;
import X.InterfaceC1071440dsZ;
import X.InterfaceC19359610hr;
import X.ViewOnAttachStateChangeListenerC2340608zZ;
import Y.ACListenerS53S0100000_16;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.quick.helper.SearchBadgeReplaceSpan;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentVideoDescViewHolder extends AbstractC1043860dA5 implements View.OnClickListener, InterfaceC19359610hr {
    public final Lazy A;
    public boolean B;
    public ValueAnimator C;
    public VideoCommentPageParam D;
    public final C644350P9a b;
    public final Context c;
    public final Activity d;
    public final View e;
    public final SmartAvatarImageView f;
    public final DmtTextView g;
    public final CommentTextView h;
    public final ViewGroup i;
    public final View j;
    public final ConstraintLayout k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxTextView f8955m;
    public final int n;
    public final InterfaceC1071440dsZ o;
    public final int p;
    public User q;
    public Aweme r;
    public CommentVideoDescStruct s;

    /* renamed from: t, reason: collision with root package name */
    public CommentItemViewState f8956t;
    public String u;
    public String v;
    public int w;
    public String x;
    public boolean y;
    public final CommentColorViewModel z;

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
    }

    static {
        new HashMap();
    }

    public final boolean isDarkMode() {
        CommentColorViewModel commentColorViewModel = this.z;
        if (commentColorViewModel != null) {
            return commentColorViewModel.Zk1();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            j2(view, this);
        } else {
            OperateMonitor.onClick(view, CommentVideoDescViewHolder.class.getName());
            j2(view, this);
        }
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
        if (exc != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
        }
        DmtToast.makeNeutralToast(this.c, R.string.__res_0x7f11316d, 0).show();
    }

    public final void onStateChangedEvent(Lifecycle.Event event) {
        Aweme aweme;
        Spannable spannable;
        boolean z;
        if (C23640097z.LIZ[event.ordinal()] == 1 && (aweme = this.r) != null) {
            CharSequence text = this.h.getText();
            if ((text instanceof Spannable) && (spannable = (Spannable) text) != null) {
                boolean zLIZJ = C21588319Ty.LIZIZ.LIZJ(this.c, aweme, this.v);
                C19U4[] c19u4Arr = (C19U4[]) spannable.getSpans(0, spannable.length(), C19U4.class);
                if (c19u4Arr != null && c19u4Arr.length != 0) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = !z;
                if (!zLIZJ && z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryUpdateDesc comment ");
                    sb.append(aweme.getAid());
                    sb.append(' ');
                    sb.append(aweme.hashCode());
                    Log.d("ConvertTag", StringBuilderCache.release(sb));
                    CommentVideoDescStruct commentVideoDescStruct = this.s;
                    if (commentVideoDescStruct != null) {
                        k2(commentVideoDescStruct, this.h);
                    }
                }
            }
        }
    }

    public final Map i2(int i, CommentVideoDescStruct commentVideoDescStruct) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (PhotosService.LIZIZ.LJIIL(this.r)) {
            str = "aweme_image";
        } else {
            str = "aweme_video";
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_type", str);
        eventMapBuilderNewBuilder.appendParam("words_source", "title_named_entity");
        eventMapBuilderNewBuilder.appendParam("search_position", this.v);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", commentVideoDescStruct.getAwemeId());
        eventMapBuilderNewBuilder.appendParam("words_num", i);
        return eventMapBuilderNewBuilder.builder();
    }

    public final Map<String, String> h2(TextExtraStruct textExtraStruct, String str) {
        String str2;
        InterfaceC1051350dMA commentTrackNode;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (PhotosService.LIZIZ.LJIIL(this.r)) {
            str2 = "aweme_image";
        } else {
            str2 = "aweme_video";
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_type", str2);
        eventMapBuilderNewBuilder.appendParam("words_source", "title_named_entity");
        eventMapBuilderNewBuilder.appendParam("search_position", this.v);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", str);
        eventMapBuilderNewBuilder.appendParam("group_id", textExtraStruct.getSearchQueryId());
        eventMapBuilderNewBuilder.appendParam("words_position", textExtraStruct.getSearchRank());
        eventMapBuilderNewBuilder.appendParam("words_content", textExtraStruct.getSearchText());
        if (CommentOptForCommentTrack.LIZ()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            VideoCommentPageParam videoCommentPageParam = this.D;
            if (videoCommentPageParam != null) {
                commentTrackNode = videoCommentPageParam.getCommentTrackNode();
            } else {
                commentTrackNode = null;
            }
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, commentTrackNode, SupportedCmtTrackChainEvents.TRENDING_WORDS_CLICK);
        }
        return eventMapBuilderNewBuilder.builder();
    }

    public static void j2(View view, CommentVideoDescViewHolder commentVideoDescViewHolder) {
        Integer numValueOf;
        String uid;
        boolean z;
        String simpleName = null;
        if (!C1068710doA.LIZ(C1050820dLJ.LIZ(commentVideoDescViewHolder.r), commentVideoDescViewHolder.D, 6) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null && ((numValueOf.intValue() == R.id.avatar || numValueOf.intValue() == R.id.title) && !NoDoubleClickUtils.isDoubleClick(view))) {
            User user = commentVideoDescViewHolder.q;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!TextUtils.isEmpty(uid)) {
                if (view.getId() == R.id.avatar) {
                    z = true;
                } else {
                    z = false;
                }
                C1039670d3K.LIZLLL(commentVideoDescViewHolder.b, commentVideoDescViewHolder.s, z, "click_comment_head");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(commentVideoDescViewHolder.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.com369", "com_ss_android_ugc_aweme_comment_adapter_CommentVideoDescViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v46, types: [com.ss.android.ugc.aweme.model.TextExtraStruct] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder] */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.view.View, android.widget.TextView, com.ss.android.ugc.aweme.view.CommentTextView] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.ss.android.ugc.aweme.search.ISearchService] */
    public final void k2(final CommentVideoDescStruct commentVideoDescStruct, CommentTextView commentTextView) {
        int i;
        String strLJI;
        boolean zIsDarkMode;
        int i2;
        boolean z;
        CommentColorMode commentColorMode;
        List<TextExtraStruct> listLJIIIIZZ;
        String uid;
        User user;
        String uid2;
        int i3;
        String searchText;
        int iIndexOf$default;
        int length;
        int length2;
        CommentColorMode commentColorModeYk1;
        int i4;
        CommentColorMode commentColorMode2;
        CommentColorMode commentColorModeYk12;
        if (commentVideoDescStruct == null) {
            return;
        }
        CommentViewHolderParam commentViewHolderParam = commentVideoDescStruct.getCommentViewHolderParam();
        Integer num = null;
        if (commentViewHolderParam != null) {
            commentViewHolderParam.setFolded(null);
        }
        PhotosService photosService = PhotosService.LIZIZ;
        if (photosService.LJIIL(this.r)) {
            i = 0;
            strLJI = C1042140d7J.LJI(commentVideoDescStruct, true, false, false, true);
        } else {
            i = 0;
            strLJI = C1042140d7J.LJI(commentVideoDescStruct, true, false, false, false);
        }
        String str = "";
        if (this.r != null) {
            DescCommonHelper.LIZ.getClass();
            if (strLJI == null) {
                strLJI = "";
            }
            strLJI.toString();
        }
        if (!TextUtils.isEmpty(strLJI)) {
            commentTextView.setText(strLJI);
            commentTextView.setVisibility(i);
            commentTextView.getLayoutParams().height = -2;
            commentTextView.requestLayout();
            CommentColorViewModel commentColorViewModel = this.z;
            if (commentColorViewModel == null || (commentColorModeYk12 = commentColorViewModel.Yk1()) == null) {
                commentColorModeYk12 = CommentColorMode.MODE_LIGHT;
            }
            C846490X2m.LIZ(commentTextView, commentColorModeYk12, this.n);
        } else {
            commentTextView.setVisibility(8);
        }
        if (this.B) {
            zIsDarkMode = C1041280d5v.LIZLLL(C1041280d5v.LIZJ());
        } else {
            zIsDarkMode = isDarkMode();
        }
        this.h.setMovementMethod(LinkMovementMethod.getInstance());
        CommentTextView commentTextView2 = this.h;
        Resources resources = this.c.getResources();
        if (!zIsDarkMode) {
            i2 = R.color.__res_0x7f0601f4;
        } else {
            i2 = R.color.Secondary;
        }
        commentTextView2.setOutSetSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        this.h.setSpanClickListener(new CommentTextView.OnSpanClickListener() { // from class: X.0dZy
            /* JADX WARN: Removed duplicated region for block: B:72:0x0267  */
            @Override // com.ss.android.ugc.aweme.view.CommentTextView.OnSpanClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick(android.view.View r31, com.ss.android.ugc.aweme.model.TextExtraStruct r32) {
                /*
                    Method dump skipped, instructions count: 863
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1059910dZy.onClick(android.view.View, com.ss.android.ugc.aweme.model.TextExtraStruct):void");
            }
        });
        if (photosService.LJIIL(this.r)) {
            if (zIsDarkMode) {
                commentColorMode2 = CommentColorMode.MODE_DARK;
            } else {
                commentColorMode2 = CommentColorMode.MODE_LIGHT;
            }
            z = 0;
            listLJIIIIZZ = C1042140d7J.LJIIIZ(commentVideoDescStruct, false, true, commentColorMode2, true, null, false, C1042140d7J.LIZ);
        } else {
            z = 0;
            if (zIsDarkMode) {
                commentColorMode = CommentColorMode.MODE_DARK;
            } else {
                commentColorMode = CommentColorMode.MODE_LIGHT;
            }
            listLJIIIIZZ = C1042140d7J.LJIIIIZZ(commentVideoDescStruct, commentColorMode);
        }
        List<? extends TextExtraStruct> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJIIIIZZ);
        if (C1066980dlN.LIZJ(this.r)) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex(C1066980dlN.LIZ(this.r)), this.h.getText(), z, 2, null);
            CommentColorViewModel commentColorViewModel2 = this.z;
            if (commentColorViewModel2 == null || (commentColorModeYk1 = commentColorViewModel2.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            if (commentColorModeYk1 == CommentColorMode.MODE_DARK) {
                i4 = R.color.Secondary;
            } else {
                i4 = R.color.__res_0x7f0601f4;
            }
            if (matchResultFind$default != null) {
                CommentTextView commentTextView3 = this.h;
                Aweme aweme = this.r;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
                Context mContext = this.c;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                CharSequence charSequenceLIZIZ = C1066980dlN.LIZIZ(aweme, spannableStringBuilder, mContext, i4, matchResultFind$default.getValue(), this.v);
                if (charSequenceLIZIZ == null) {
                    charSequenceLIZIZ = this.h.getText();
                }
                commentTextView3.setText(charSequenceLIZIZ);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i5 = 0;
        for (TextExtraStruct textExtraStruct : mutableList) {
            if (textExtraStruct.getType() == 5 && (searchText = textExtraStruct.getSearchText()) != null && searchText.length() != 0) {
                textExtraStruct.setCustomSpan(num);
                if (strLJI != null) {
                    String searchText2 = textExtraStruct.getSearchText();
                    if (searchText2 == null) {
                        searchText2 = "";
                    }
                    iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJI, searchText2, (int) z, z, 6, (Object) null);
                } else {
                    iIndexOf$default = 0;
                }
                textExtraStruct.setStart(iIndexOf$default);
                if (textExtraStruct.getStart() < 0) {
                    textExtraStruct.setClickable(z);
                } else {
                    int start = textExtraStruct.getStart();
                    String searchText3 = textExtraStruct.getSearchText();
                    if (searchText3 != null) {
                        length = searchText3.length();
                    } else {
                        length = 0;
                    }
                    textExtraStruct.setEnd(start + length);
                    int end = textExtraStruct.getEnd();
                    if (strLJI != null) {
                        length2 = strLJI.length();
                    } else {
                        length2 = 0;
                    }
                    if (end <= length2 && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                        if (textExtraStruct.isHideSearchWords()) {
                            String searchText4 = textExtraStruct.getSearchText();
                            Intrinsics.checkNotNull(searchText4);
                            linkedHashSet.add(searchText4);
                            textExtraStruct.setClickable(z);
                            String str2 = textExtraStruct.searchExtra;
                            if (str2 != null) {
                                try {
                                    String strOptString = new JSONObject(str2).optString("vir_impression_extra_info");
                                    if (strOptString != null) {
                                        linkedHashSet2.add(strOptString);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.com369", "hseateex", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            String awemeId = commentVideoDescStruct.getAwemeId();
                            if (awemeId == null) {
                                awemeId = "";
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show_masked", h2(textExtraStruct, awemeId), "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "handleSearchTextExtra", "(Ljava/util/List;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
                        } else {
                            for (TextExtraStruct textExtraStruct2 : mutableList) {
                                if (5 != textExtraStruct2.getType() && 7 != textExtraStruct2.getType() && 8 != textExtraStruct2.getType() && textExtraStruct.getEnd() > textExtraStruct2.getStart() && textExtraStruct.getStart() < textExtraStruct2.getEnd()) {
                                    textExtraStruct.setClickable(z);
                                }
                            }
                            if (!textExtraStruct.isHideSearchWords()) {
                                String awemeId2 = commentVideoDescStruct.getAwemeId();
                                if (awemeId2 == null) {
                                    awemeId2 = "";
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", h2(textExtraStruct, awemeId2), "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "handleSearchTextExtra", "(Ljava/util/List;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
                                CommentTextView commentTextView4 = this.h;
                                C1225360hsp c1225360hsp = new C1225360hsp(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commentTextView4.getContext().getResources(), R.color.__res_0x7f0601f4), textExtraStruct.getStart(), textExtraStruct.getEnd(), 0.0f, 998);
                                num = null;
                                SearchBadgeReplaceSpan searchBadgeReplaceSpan = new SearchBadgeReplaceSpan(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commentTextView4.getContext().getResources(), R.color.__res_0x7f0601f4), null);
                                searchBadgeReplaceSpan.c = c1225360hsp;
                                textExtraStruct.setCustomSpan(searchBadgeReplaceSpan);
                            } else {
                                num = null;
                            }
                            textExtraStruct.setSearchRank(i5);
                            i5++;
                        }
                    } else {
                        num = null;
                        textExtraStruct.setClickable(z);
                    }
                }
                num = null;
                break;
            }
        }
        if (i5 > 0) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", (Map<String, String>) i2(i5, commentVideoDescStruct), "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "handleSearchTextExtra", "(Ljava/util/List;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        }
        if (!linkedHashSet.isEmpty()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show_masked", (Map<String, String>) i2(i5, commentVideoDescStruct), "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder", "handleSearchTextExtra", "(Ljava/util/List;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
            ?? LIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
            String awemeId3 = commentVideoDescStruct.getAwemeId();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("keywords_title_named_entity", linkedHashSet);
            linkedHashMap.put("impression_extra_title_named_entity", linkedHashSet2);
            LIZ.LLILL(awemeId3, linkedHashMap, z);
        }
        CommentTextView commentTextView5 = this.h;
        CommentDependService.Companion.getClass();
        commentTextView5.setTextExtraList(mutableList, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(z).isChallengeToHashTag()));
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null && (uid = userLIZJ.getUid()) != null && uid.length() != 0 && (user = this.q) != null && (uid2 = user.getUid()) != null && uid2.length() != 0 && Intrinsics.areEqual(uid, uid2)) {
            C21588319Ty c21588319Ty = C21588319Ty.LIZIZ;
            if (c21588319Ty.LIZJ(this.c, this.r, this.v)) {
                if (C21629519e6.LJJJIL(this.r)) {
                    i3 = R.drawable.__res_0x7f084bb9;
                } else {
                    i3 = R.drawable.__res_0x7f084bbd;
                }
                SpannableStringBuilder spannableStringBuilderLIZIZ = c21588319Ty.LIZIZ(this.c, this.r, this.v, Integer.valueOf(this.w), false, R.style.__res_0x7f120498, Integer.valueOf(i3), false, num, AFLambdaS322S0000000_24.get$arr$(32));
                if (spannableStringBuilderLIZIZ != null) {
                    ?? text = commentTextView.getText();
                    if (text != 0) {
                        str = text;
                    }
                    spannableStringBuilderLIZIZ.append((CharSequence) str);
                    commentTextView.setText(spannableStringBuilderLIZIZ);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentVideoDescViewHolder(final View view, C1043750d9u c1043750d9u, C644350P9a c644350P9a) {
        boolean zAl1;
        int i;
        int marginStart;
        int marginEnd;
        int marginEnd2;
        ComponentActivity componentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        int i2;
        new RecyclerView.ViewHolder(view) { // from class: X.0dA5
            public final View a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.a = view;
            }
        };
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = c644350P9a;
        Context context = view.getContext();
        this.c = context;
        Context context2 = view.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        this.d = (Activity) context2;
        this.e = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = smartAvatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        CommentTextView commentTextView = (CommentTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = commentTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.i = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eda);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_8_res_0x7f0a1ff6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f8955m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        CommentDependService.Companion.getClass();
        InterfaceC1071440dsZ interfaceC1071440dsZCreateCommentVideoTagView = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).createCommentVideoTagView(viewGroup);
        this.o = interfaceC1071440dsZCreateCommentVideoTagView;
        this.p = (int) UIUtils.dip2Px(context, 32.0f);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 91));
        RoundingParams roundingParams = smartAvatarImageView.getHierarchy().getRoundingParams();
        if (roundingParams != null) {
            roundingParams.setBorderWidth(UnitUtils.dp2px(0.5d));
            Resources resources = smartAvatarImageView.getResources();
            CommentColorViewModel commentColorViewModel = this.z;
            if ((commentColorViewModel != null && commentColorViewModel.al1()) || isDarkMode()) {
                i2 = R.color.BGPrimary;
            } else {
                i2 = R.color.LineReverse2;
            }
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        if (interfaceC1071440dsZCreateCommentVideoTagView != null) {
            interfaceC1071440dsZCreateCommentVideoTagView.LJ(new ACListenerS53S0100000_16(this, 41));
        }
        if (view.getContext() instanceof FragmentActivity) {
            Context context3 = view.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.z = C1041280d5v.LIZIZ((FragmentActivity) context3);
        }
        CommentColorViewModel commentColorViewModel2 = this.z;
        if (commentColorViewModel2 != null) {
            zAl1 = commentColorViewModel2.al1();
        } else {
            zAl1 = false;
        }
        if (zAl1) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060198));
            commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commentTextView.getResources(), R.color.TextPrimary));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getContext(), R.color.__res_0x7f0600fc));
        } else if (isDarkMode()) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060097));
            commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(commentTextView.getResources(), R.color.__res_0x7f060095));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getContext(), R.color.__res_0x7f0600fc));
        }
        Context context4 = view.getContext();
        CommentColorViewModel commentColorViewModel3 = this.z;
        if (commentColorViewModel3 != null && commentColorViewModel3.al1()) {
            i = R.color.__res_0x7f060187;
        } else if (isDarkMode()) {
            i = R.color.__res_0x7f060098;
        } else {
            i = R.color.__res_0x7f060192;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, i));
        this.n = commentTextView.getLineHeight();
        Context context5 = view.getContext();
        if ((context5 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context5) != null && c1043750d9u != null && (mutableLiveData = c1043750d9u.s) != null) {
            mutableLiveData.observe(componentActivity, new C2278108pU(new ALambdaS908S0100000_24(this, 144)));
        }
        commentTextView.setLineSpacing(0.0f, 1.3f);
        ViewGroup.LayoutParams layoutParams = smartAvatarImageView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            marginStart = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = smartAvatarImageView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginEnd = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
        } else {
            marginEnd = 0;
        }
        C1065250dia.LIZ(smartAvatarImageView, marginStart, marginEnd, (int) C085A.LIZIZ(1), (int) C085A.LIZIZ(1));
        ViewGroup.LayoutParams layoutParams3 = smartAvatarImageView.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            marginEnd2 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams3);
        } else {
            marginEnd2 = 0;
        }
        C1065250dia.LIZ(dmtTextView, -marginEnd2, (int) C085A.LIZIZ(30), 0, 0);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC2340608zZ(this));
    }
}
