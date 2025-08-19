package com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder;

import X.AbstractC1079100e4v;
import X.C047S;
import X.C1035690cwu;
import X.C1065300dif;
import X.C1065550dj4;
import X.C1079090e4u;
import X.C1894460zI1;
import X.C19K3;
import X.InterfaceC1050640dL1;
import X.InterfaceC1060610db6;
import X.InterfaceC1297504vi;
import Y.ACListenerS25S0300000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.commentlist.widget.CommentHeaderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder.CommentViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget.CommentDiggView;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentViewHolder extends RecyclerView.ViewHolder implements InterfaceC1060610db6 {
    public final View a;
    public final View b;
    public final CommentHeaderView c;
    public final CommentDiggView d;
    public final TextView e;
    public final GridView f;
    public final TextView g;
    public final TextView h;
    public final C19K3 i;
    public int j;
    public InterfaceC1050640dL1 k;
    public PromotionProductCommentDTO l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9057m;
    public boolean n;

    @Override // X.InterfaceC1060610db6
    public final void X1() {
        this.f9057m = true;
        if (this.n) {
            attachToWindow();
            this.n = false;
        }
    }

    public final void attachToWindow() {
        Long id;
        String string;
        Long id2;
        if (!this.f9057m) {
            this.n = true;
            return;
        }
        PromotionProductCommentDTO promotionProductCommentDTO = this.l;
        if (promotionProductCommentDTO != null && (id = promotionProductCommentDTO.getId()) != null && (string = id.toString()) != null) {
            InterfaceC1050640dL1 interfaceC1050640dL1 = this.k;
            if (interfaceC1050640dL1 != null && interfaceC1050640dL1.Vx0(string)) {
                return;
            }
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i = this.j;
            PromotionProductCommentDTO promotionProductCommentDTO2 = this.l;
            if (promotionProductCommentDTO2 != null) {
                id2 = promotionProductCommentDTO2.getId();
            } else {
                id2 = null;
            }
            C1035690cwu c1035690cwu = new C1035690cwu();
            c1035690cwu.LJ = Integer.valueOf(i + 1);
            c1035690cwu.LJFF = id2;
            C1065300dif.LIZ(c1035690cwu, context);
            InterfaceC1050640dL1 interfaceC1050640dL12 = this.k;
            if (interfaceC1050640dL12 == null) {
                return;
            }
            interfaceC1050640dL12.UG(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gs4);
        this.c = (CommentHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gs0);
        this.d = (CommentDiggView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gso);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gti);
        this.e = textView;
        this.f = (GridView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gs9);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gth);
        this.g = textView2;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gtq);
        this.h = textView3;
        this.i = new C19K3();
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0dj5
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.attachToWindow();
            }
        });
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context);
        commentColorModeLLIL = commentColorModeLLIL == null ? CommentColorMode.MODE_LIGHT : commentColorModeLLIL;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setTextColor(CommentColorUtil.LIZ(context2, R.color.TextPrimary, commentColorModeLLIL));
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setTextColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f060187, commentColorModeLLIL));
        Context context4 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView3.setTextColor(CommentColorUtil.LIZ(context4, R.color.__res_0x7f060198, commentColorModeLLIL));
    }

    @Override // X.InterfaceC1060610db6
    public final void O1(PromotionProductCommentDTO promotionProductCommentDTO, InterfaceC1050640dL1 interfaceC1050640dL1, int i) {
        if (promotionProductCommentDTO instanceof PromotionProductCommentDTO) {
            h2(promotionProductCommentDTO, interfaceC1050640dL1, null, i);
        }
    }

    public final void h2(PromotionProductCommentDTO promotionProductCommentDTO, InterfaceC1050640dL1 interfaceC1050640dL1, PostCommentManager postCommentManager, int i) {
        boolean zBooleanValue;
        long jLongValue;
        RelativeLayout.LayoutParams layoutParams;
        List<PromotionVideoInfo> videos;
        RelativeLayout.LayoutParams layoutParams2;
        String string;
        int size;
        int size2;
        RelativeLayout.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        RelativeLayout.LayoutParams layoutParams5;
        if (promotionProductCommentDTO == null) {
            return;
        }
        if (postCommentManager != null) {
            postCommentManager.e = promotionProductCommentDTO.getProductId();
        }
        CommentHeaderView commentHeaderView = this.c;
        commentHeaderView.getClass();
        FrescoHelper.LIZJ(commentHeaderView.a, C1894460zI1.LIZ(promotionProductCommentDTO.getUserAvatar()));
        commentHeaderView.b.setText(promotionProductCommentDTO.getUserName());
        commentHeaderView.c.setText(promotionProductCommentDTO.getSku());
        CommentDiggView commentDiggView = this.d;
        commentDiggView.getClass();
        commentDiggView.c = promotionProductCommentDTO;
        commentDiggView.f = interfaceC1050640dL1;
        Boolean liked = promotionProductCommentDTO.getLiked();
        if (liked != null) {
            zBooleanValue = liked.booleanValue();
        } else {
            zBooleanValue = false;
        }
        commentDiggView.d = zBooleanValue;
        Long likes = promotionProductCommentDTO.getLikes();
        if (likes != null) {
            jLongValue = likes.longValue();
        } else {
            jLongValue = 0;
        }
        commentDiggView.e = jLongValue;
        commentDiggView.g = i;
        commentDiggView.LIZ(jLongValue, commentDiggView.d);
        TimonTransmit.android_view_View_postDelayed(this.d, new Runnable() { // from class: X.0dj3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                ViewGroup.LayoutParams layoutParams6 = this.a.c.getLayoutParams();
                if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    CommentViewHolder commentViewHolder = this.a;
                    marginLayoutParams.setMargins(C047S.LIZ(16), 0, commentViewHolder.d.getWidth() + C047S.LIZ(4), 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commentViewHolder.c, marginLayoutParams);
                }
                ViewGroup.LayoutParams layoutParams7 = this.a.e.getLayoutParams();
                if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                    CommentViewHolder commentViewHolder2 = this.a;
                    marginLayoutParams2.setMargins(C047S.LIZ(56), C047S.LIZ(6), commentViewHolder2.d.getWidth() + C047S.LIZ(4), 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commentViewHolder2.e, marginLayoutParams2);
                }
            }
        }, 8L);
        this.e.setText(promotionProductCommentDTO.getContent());
        this.j = i;
        this.k = interfaceC1050640dL1;
        this.l = promotionProductCommentDTO;
        if (i == 0) {
            this.b.setPadding(0, C047S.LIZ(16), 0, C047S.LIZ(12));
        } else {
            this.b.setPadding(0, 0, 0, C047S.LIZ(12));
        }
        ViewGroup.LayoutParams layoutParams6 = this.g.getLayoutParams();
        if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams6;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.removeRule(3);
        }
        List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentDTO.getPhotos();
        if ((photos == null || photos.isEmpty()) && 1 != 0 && ((videos = promotionProductCommentDTO.getVideos()) == null || videos.isEmpty())) {
            GridView mediaGridView = this.f;
            Intrinsics.checkNotNullExpressionValue(mediaGridView, "mediaGridView");
            mediaGridView.setVisibility(8);
            ViewGroup.LayoutParams layoutParams7 = this.g.getLayoutParams();
            if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                layoutParams2.addRule(3, R.id.gti);
            }
        } else {
            List<PromotionVideoInfo> videos2 = promotionProductCommentDTO.getVideos();
            if (videos2 != null) {
                size = videos2.size();
            } else {
                size = 0;
            }
            List<PromotionProductCommentPhotoDTO> photos2 = promotionProductCommentDTO.getPhotos();
            if (photos2 != null) {
                size2 = photos2.size();
            } else {
                size2 = 0;
            }
            if (size + size2 == 4) {
                ViewGroup.LayoutParams layoutParams8 = this.f.getLayoutParams();
                if ((layoutParams8 instanceof RelativeLayout.LayoutParams) && (layoutParams5 = (RelativeLayout.LayoutParams) layoutParams8) != null) {
                    layoutParams5.width = (C047S.LIZ(88) * 2) + C047S.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams5);
                }
                this.f.setNumColumns(2);
            } else {
                ViewGroup.LayoutParams layoutParams9 = this.f.getLayoutParams();
                if ((layoutParams9 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams9) != null) {
                    layoutParams3.width = (C047S.LIZ(88) * 3) + (C047S.LIZ(4) * 2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams3);
                }
                this.f.setNumColumns(3);
            }
            GridView mediaGridView2 = this.f;
            Intrinsics.checkNotNullExpressionValue(mediaGridView2, "mediaGridView");
            mediaGridView2.setVisibility(0);
            ViewGroup.LayoutParams layoutParams10 = this.g.getLayoutParams();
            if ((layoutParams10 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams10) != null) {
                layoutParams4.addRule(3, R.id.gs9);
            }
            GridView gridView = this.f;
            final C1079090e4u c1079090e4u = new C1079090e4u();
            ((ArrayList) c1079090e4u.a).clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<PromotionVideoInfo> videos3 = promotionProductCommentDTO.getVideos();
            if (videos3 != null) {
                for (final PromotionVideoInfo promotionVideoInfo : videos3) {
                    arrayList.add(new AbstractC1079100e4v(promotionVideoInfo) { // from class: X.0dj7
                        public final PromotionVideoInfo LIZ;

                        @Override // X.AbstractC1079100e4v
                        public final PromotionProductCommentPhotoDTO LIZ() {
                            return null;
                        }

                        @Override // X.AbstractC1079100e4v
                        public final int LIZIZ() {
                            return 1;
                        }

                        @Override // X.AbstractC1079100e4v
                        public final PromotionVideoInfo LIZJ() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = promotionVideoInfo;
                        }
                    });
                }
            }
            List<PromotionProductCommentPhotoDTO> photos3 = promotionProductCommentDTO.getPhotos();
            if (photos3 != null) {
                for (final PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTO : photos3) {
                    arrayList2.add(new AbstractC1079100e4v(promotionProductCommentPhotoDTO) { // from class: X.0dj6
                        public final PromotionProductCommentPhotoDTO LIZ;

                        @Override // X.AbstractC1079100e4v
                        public final int LIZIZ() {
                            return 2;
                        }

                        @Override // X.AbstractC1079100e4v
                        public final PromotionVideoInfo LIZJ() {
                            return null;
                        }

                        @Override // X.AbstractC1079100e4v
                        public final PromotionProductCommentPhotoDTO LIZ() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = promotionProductCommentPhotoDTO;
                        }
                    });
                }
            }
            ((ArrayList) c1079090e4u.a).addAll(arrayList);
            ((ArrayList) c1079090e4u.a).addAll(arrayList2);
            c1079090e4u.notifyDataSetChanged();
            c1079090e4u.b = new InterfaceC1297504vi() { // from class: com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder.CommentViewHolder$bind$4$1
                @Override // X.InterfaceC1297504vi
                public final void LIZ(AbstractC1079100e4v mediaInfo, int i2) {
                    String mainUrl;
                    String posterUrl;
                    Integer numValueOf;
                    String url;
                    Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                    ArrayList arrayList3 = new ArrayList();
                    for (AbstractC1079100e4v abstractC1079100e4v : c1079090e4u.a) {
                        Integer numValueOf2 = null;
                        if (abstractC1079100e4v.LIZIZ() == 1) {
                            PromotionVideoInfo promotionVideoInfoLIZJ = abstractC1079100e4v.LIZJ();
                            GalleryMediaModel.Companion companion = GalleryMediaModel.Companion;
                            if (promotionVideoInfoLIZJ != null) {
                                mainUrl = promotionVideoInfoLIZJ.getMainUrl();
                                posterUrl = promotionVideoInfoLIZJ.getPosterUrl();
                                numValueOf = Integer.valueOf((int) promotionVideoInfoLIZJ.getWidth());
                                numValueOf2 = Integer.valueOf((int) promotionVideoInfoLIZJ.getHeight());
                            } else {
                                mainUrl = null;
                                posterUrl = null;
                                numValueOf = null;
                            }
                            arrayList3.add(companion.transferToVideoModel(mainUrl, posterUrl, numValueOf, numValueOf2, null));
                        } else if (abstractC1079100e4v.LIZIZ() == 2) {
                            GalleryMediaModel.Companion companion2 = GalleryMediaModel.Companion;
                            PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZ = abstractC1079100e4v.LIZ();
                            if (promotionProductCommentPhotoDTOLIZ != null) {
                                url = promotionProductCommentPhotoDTOLIZ.getUrl();
                            } else {
                                url = null;
                            }
                            arrayList3.add(companion2.transferToImageModel(url, null));
                        }
                    }
                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService != null) {
                        CommentViewHolder commentViewHolder = this;
                        iEShoppingService.enterGalleryViewer(i2, commentViewHolder.a, arrayList3, new ALambdaS855S0100000_24(commentViewHolder, 422));
                    }
                    CommentViewHolder commentViewHolder2 = this;
                    commentViewHolder2.i.pauseVideoPlaying(commentViewHolder2.a);
                }
            };
            gridView.setAdapter((ListAdapter) c1079090e4u);
        }
        TextView textView = this.g;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String commentTime = promotionProductCommentDTO.getCommentTime();
        if (commentTime == null) {
            commentTime = "";
        }
        try {
            if (StringUtilsKt.isNonNullOrEmpty(commentTime)) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
                long time = simpleDateFormat.parse(commentTime).getTime();
                long timeInMillis = Calendar.getInstance().getTimeInMillis() - time;
                if (timeInMillis < 60000) {
                    string = context.getString(R.string.just_now);
                } else if (timeInMillis < 3600000) {
                    string = context.getString(R.string.minutes_ago, Long.valueOf(timeInMillis / 60000));
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    if (time >= calendar.getTimeInMillis()) {
                        string = context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
                    } else {
                        calendar.add(6, -1);
                        long timeInMillis2 = calendar.getTimeInMillis();
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTimeInMillis(time);
                        if (time >= timeInMillis2) {
                            SimpleDateFormat simpleDateFormat2 = C1065550dj4.LIZJ;
                            synchronized (simpleDateFormat2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                                sb.append(simpleDateFormat2.format(calendar2.getTime()));
                                string = StringBuilderCache.release(sb);
                            }
                        } else if (timeInMillis < 345600000) {
                            string = context.getString(R.string.__res_0x7f1122b9, Long.valueOf(timeInMillis / 86400000));
                        } else {
                            Calendar calendar3 = Calendar.getInstance();
                            calendar3.set(6, 1);
                            calendar3.set(11, 0);
                            calendar3.set(12, 0);
                            calendar3.set(13, 0);
                            if (time >= calendar3.getTimeInMillis()) {
                                SimpleDateFormat simpleDateFormat3 = C1065550dj4.LIZIZ;
                                synchronized (simpleDateFormat3) {
                                    string = simpleDateFormat3.format(calendar2.getTime());
                                }
                            } else {
                                SimpleDateFormat simpleDateFormat4 = C1065550dj4.LIZ;
                                synchronized (simpleDateFormat4) {
                                    string = simpleDateFormat4.format(calendar2.getTime());
                                }
                            }
                        }
                    }
                }
            } else {
                string = "";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.com310", "forcom1ctides1", "java/lang/Exception", ProfileManager.VERSION);
            string = "";
        }
        textView.setText(string);
        TextView tvReply = this.h;
        Intrinsics.checkNotNullExpressionValue(tvReply, "tvReply");
        tvReply.setVisibility(8);
        if (postCommentManager != null) {
            this.h.setText("回复");
            TextView tvReply2 = this.h;
            Intrinsics.checkNotNullExpressionValue(tvReply2, "tvReply");
            tvReply2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS25S0300000_24(promotionProductCommentDTO, this, postCommentManager, 11));
        }
    }
}
