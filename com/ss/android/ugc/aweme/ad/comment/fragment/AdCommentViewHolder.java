package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.C0QSZ;
import X.C1060600db5;
import X.C1066060djt;
import X.C207520162h;
import X.C2227308hI;
import X.C2234781CSb;
import X.C829940WaL;
import X.InterfaceC1060590db4;
import Y.ACListenerS0S0210000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS29S0200000_16;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.ab.AdCommentIconConfig;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.User;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class AdCommentViewHolder extends RecyclerView.ViewHolder implements InterfaceC1060590db4 {
    public final Fragment a;
    public final Context b;
    public final boolean c;
    public final C0QSZ d;
    public final View e;
    public final SmartAvatarImageView f;
    public final TextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final TextView j;
    public final SmartImageView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f8468m;
    public final TextView n;
    public final DuxTextView o;
    public final ConstraintLayout p;
    public final C1066060djt q;
    public final C1066060djt r;
    public final String[] s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Integer> f8469t;
    public Function1<? super FeedBackModel, Unit> u;
    public Function1<? super String, Unit> v;
    public FeedBackModel w;
    public final Lazy x;

    @Override // X.InterfaceC1060590db4
    public final void LJJIIJ() {
        l2();
    }

    public final void l2() {
        FeedBackModel feedBackModel = this.w;
        if (feedBackModel != null) {
            if (feedBackModel.getUserDigged()) {
                this.n.setTextColor(-119723);
                this.f8468m.setColorFilter(-119723);
                this.f8468m.setAlpha(1.0f);
                this.f8468m.setImageResource(R.drawable.__res_0x7f082cfd);
            } else {
                if (this.c) {
                    if (TiktokSkinHelper.isNightMode()) {
                        this.f8468m.setColorFilter(-1);
                        this.f8468m.setAlpha(0.5f);
                    } else {
                        this.f8468m.setColorFilter(-15329245);
                        this.f8468m.setAlpha(0.34f);
                    }
                    TextView textView = this.n;
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198));
                } else {
                    this.n.setTextColor(-1726605277);
                    this.f8468m.setColorFilter(-15329245);
                    this.f8468m.setAlpha(0.34f);
                }
                this.f8468m.setImageResource(R.drawable.__res_0x7f082d02);
            }
            this.n.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(feedBackModel.getDiggCount())));
        }
    }

    @Override // X.InterfaceC1060590db4
    public final void L0(Function1<? super FeedBackModel, Unit> function1) {
        this.u = function1;
    }

    @Override // X.InterfaceC1060590db4
    public final void U(Function1<? super String, Unit> function1) {
        this.v = function1;
    }

    @Override // X.InterfaceC1060590db4
    public final void z(C1060600db5 comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        FeedBackModel feedBackModel = comment.LJ;
        if (feedBackModel != null) {
            this.q.LIZ.LIZJ(h2(feedBackModel));
        }
    }

    public final CharSequence h2(FeedBackModel feedBackModel) {
        String feedBackDetail;
        String llmExtractHighlight = feedBackModel.getLlmExtractHighlight();
        if (llmExtractHighlight != null && llmExtractHighlight.length() != 0 && (feedBackDetail = feedBackModel.getFeedBackDetail()) != null && feedBackDetail.length() != 0) {
            String feedBackDetail2 = feedBackModel.getFeedBackDetail();
            String str = "";
            if (feedBackDetail2 == null) {
                feedBackDetail2 = "";
            }
            String llmExtractHighlight2 = feedBackModel.getLlmExtractHighlight();
            if (llmExtractHighlight2 != null) {
                str = llmExtractHighlight2;
            }
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) feedBackDetail2, str, 0, false, 6, (Object) null);
            int length = str.length() + iIndexOf$default;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) feedBackDetail2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, R.color.__res_0x7f0607f8)), iIndexOf$default, length, 33);
            return spannableStringBuilder;
        }
        String feedBackDetail3 = feedBackModel.getFeedBackDetail();
        if (feedBackDetail3 == null) {
            feedBackDetail3 = "此用户未填写评价内容";
        }
        return new SpannableString(feedBackDetail3);
    }

    public final void j2(C1066060djt c1066060djt, List<String> list) {
        int size;
        String str;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (this.c) {
            ((Bitmap) this.x.getValue()).eraseColor(C829940WaL.LIZ(this.b, R.color.__res_0x7f06001d));
        } else {
            ((Bitmap) this.x.getValue()).eraseColor(135665699);
        }
        int size2 = c1066060djt.LIZIZ.size();
        for (int i = 0; i < size2; i++) {
            if (i < size) {
                c1066060djt.LIZIZ.get(i).setVisibility(0);
                if (list != null) {
                    str = list.get(i);
                } else {
                    str = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                lightenImageRequestBuilderLoad.into(c1066060djt.LIZIZ.get(i));
                lightenImageRequestBuilderLoad.LJIIZILJ = new BitmapDrawable(this.b.getResources(), (Bitmap) this.x.getValue());
                lightenImageRequestBuilderLoad.display();
                if (i == 2) {
                    c1066060djt.LIZJ.setVisibility(0);
                }
            } else {
                c1066060djt.LIZIZ.get(i).setVisibility(4);
                if (i == 2) {
                    c1066060djt.LIZJ.setVisibility(4);
                }
            }
        }
        if (size <= 0) {
            c1066060djt.LIZJ.setVisibility(8);
            Iterator<SmartImageView> it = c1066060djt.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().setVisibility(8);
            }
        } else if (size > 3) {
            c1066060djt.LIZLLL.setVisibility(0);
            c1066060djt.LIZLLL.setText("+" + (size - 3));
            return;
        }
        c1066060djt.LIZLLL.setVisibility(8);
    }

    @Override // X.InterfaceC1060590db4
    public final void S1(C1060600db5 commentTabModel, int i) {
        String nickName;
        boolean z;
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(commentTabModel, "commentTabModel");
        FeedBackModel feedBackModel = commentTabModel.LJ;
        if (feedBackModel == null) {
            return;
        }
        feedBackModel.setPosition(i);
        this.w = feedBackModel;
        this.q.LIZ.LIZJ(h2(feedBackModel));
        TextView textView = this.g;
        User user = feedBackModel.getUser();
        if (user != null) {
            nickName = user.getNickName();
        } else {
            nickName = null;
        }
        textView.setText(nickName);
        User user2 = feedBackModel.getUser();
        if (user2 != null && (avatarThumb = user2.getAvatarThumb()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
            lightenImageRequestBuilderLoad.into(this.f);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.display();
        }
        List<String> reason = feedBackModel.getReason();
        StringBuilder sb = new StringBuilder();
        if (reason != null) {
            Iterator<T> it = reason.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
        }
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.j.setVisibility(0);
            this.j.setText(sb.toString());
        } else {
            this.j.setVisibility(8);
        }
        int grade = feedBackModel.getGrade() - 1;
        if (grade >= 0 && grade < 5) {
            String[] strArr = this.s;
            if (strArr == null) {
                return;
            }
            this.k.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            layoutParams.width = DuxUnitExtensionKt.dp2px(this.f8469t.get(grade).intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strArr[grade]);
            lightenImageRequestBuilderLoad2.into(this.k);
            lightenImageRequestBuilderLoad2.resize(DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(this.f8469t.get(grade).intValue()));
            lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_START);
            lightenImageRequestBuilderLoad2.display();
        } else {
            this.k.setVisibility(8);
        }
        DuxTextView duxTextView = this.h;
        String strLIZ = C207520162h.LIZ(feedBackModel.getCreateTime() * 1000, AppContextManager.INSTANCE.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
        duxTextView.setText(new Regex("(.)").replace(strLIZ, "$1\u2060"));
        l2();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS16S0200000_2(this, feedBackModel, 291));
        j2(this.q, feedBackModel.getImageList());
        List<String> imageList = feedBackModel.getImageList();
        if (imageList != null) {
            i2(this.q, imageList, false);
        }
        FeedBackModel appendFeedback = feedBackModel.getAppendFeedback();
        if (appendFeedback != null) {
            this.p.setVisibility(0);
            this.o.setVisibility(0);
            C2234781CSb c2234781CSb = this.r.LIZ;
            String feedBackDetail = appendFeedback.getFeedBackDetail();
            if (feedBackDetail == null) {
                feedBackDetail = "此用户未填写评价内容";
            }
            c2234781CSb.LIZJ(feedBackDetail);
            this.o.setText(appendFeedback.getAppendTime());
            j2(this.r, appendFeedback.getImageList());
            List<String> imageList2 = appendFeedback.getImageList();
            if (imageList2 != null) {
                i2(this.r, imageList2, true);
            }
            if (appendFeedback.getAppendTime() == null || (appendFeedback.getImageList() == null && appendFeedback.getFeedBackDetail() == null)) {
                this.p.setVisibility(8);
                this.o.setVisibility(8);
            }
        } else {
            this.p.setVisibility(8);
            this.o.setVisibility(8);
        }
        if (this.d != null) {
            DuxTextView reply = this.i;
            Intrinsics.checkNotNullExpressionValue(reply, "reply");
            ExtensionsKt.LIZLLL(reply);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS29S0200000_16(this, feedBackModel, 21));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS29S0200000_16(this, feedBackModel, 22));
        }
    }

    public final void k2(int i, List list, boolean z) {
        Function1<? super String, Unit> function1 = this.v;
        if (function1 != null) {
            function1.invoke("more_image");
        }
        FeedBackModel feedBackModel = this.w;
        if (feedBackModel != null) {
            new AdPhotoViewerDialog(this.b, this.a, list, feedBackModel, z, this.v).show(i);
        }
    }

    public final void i2(C1066060djt c1066060djt, final List<String> list, final boolean z) {
        int size = c1066060djt.LIZIZ.size();
        for (final int i = 0; i < size; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1066060djt.LIZIZ.get(i), new View.OnClickListener() { // from class: X.04oI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1251504oI.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1251504oI viewOnClickListenerC1251504oI, View view) {
                    String simpleName;
                    viewOnClickListenerC1251504oI.a.k2(i, list, z);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1251504oI.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.fra.AdCommentViewHolder$initClickListener$1$1", "com_ss_android_ugc_aweme_ad_comment_fragment_AdCommentViewHolder$initClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1066060djt.LIZLLL, new ACListenerS0S0210000_2(this, z, list, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdCommentViewHolder(Fragment fragment, Context context, boolean z, View view, C0QSZ c0qsz) {
        super(view);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = fragment;
        this.b = context;
        this.c = z;
        this.d = c0qsz;
        int screenWidth = UIUtils.getScreenWidth(context) - UnitUtils.dp2px(76.0d);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_5_res_0x7f0a206b);
        this.f = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edf);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy1);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eed);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v1g);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eej);
        this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_9_res_0x7f0a206f);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pgt);
        this.f8468m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mvk);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15j_res_0x7f0ab6b6);
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eeb);
        ConstraintLayout rlCommentTwo = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_h);
        this.p = rlCommentTwo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = new C1066060djt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, context, z, screenWidth);
        Intrinsics.checkNotNullExpressionValue(rlCommentTwo, "rlCommentTwo");
        this.r = new C1066060djt(rlCommentTwo, context, z, screenWidth);
        this.s = (String[]) AdCommentIconConfig.LIZIZ.getValue();
        this.f8469t = CollectionsKt__CollectionsKt.mutableListOf(64, 48, 56, 40, 56);
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(116));
    }
}
