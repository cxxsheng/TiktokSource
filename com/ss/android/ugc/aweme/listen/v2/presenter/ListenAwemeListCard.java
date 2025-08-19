package com.ss.android.ugc.aweme.listen.v2.presenter;

import X.C1324120kS7;
import X.C1699130uCy;
import X.C20140813kZ;
import X.C20203913uk;
import X.C2226908hE;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeListCard extends AbsCard {
    public final C20203913uk d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d21be;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1324120kS7;
    }

    public ListenAwemeListCard(C20203913uk mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.d = mContext;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(462));
    }

    public final String LIZLLL(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public final String LJ(int i) {
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZLLL(i / 60));
            sb.append(':');
            sb.append(LIZLLL(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZLLL(i / 3600));
        sb2.append(':');
        sb2.append(LJ(i % 3600));
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        C1324120kS7 c1324120kS7;
        C20140813kZ c20140813kZ;
        Aweme aweme;
        TextView textView;
        String nickname;
        String nickname2;
        TextView textView2;
        DuxTextView duxTextView;
        SmartImageView smartImageView;
        Video video;
        UrlModel cover;
        List<String> urlList;
        String uri;
        UrlModel cover2;
        if ((c2Model instanceof C1324120kS7) && (c1324120kS7 = (C1324120kS7) c2Model) != null && (c20140813kZ = c1324120kS7.a) != null && (aweme = c20140813kZ.a) != null) {
            String str = "";
            if (c2ItemViewHolder != null && (smartImageView = (SmartImageView) c2ItemViewHolder.getView(R.id.zd_)) != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                Video video2 = aweme.getVideo();
                if (video2 == null || (cover2 = video2.getCover()) == null || (uri = cover2.getUri()) == null) {
                    uri = "";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urlList));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            if (c2ItemViewHolder != null && (duxTextView = (DuxTextView) c2ItemViewHolder.getView(R.id.zkr)) != null) {
                String desc = aweme.getDesc();
                if (desc != null) {
                    duxTextView.setText(desc);
                }
                if (aweme.isMixAweme()) {
                    C1699130uCy.LIZ.LJFF(aweme, duxTextView);
                }
            }
            if (c2ItemViewHolder != null && (textView2 = (TextView) c2ItemViewHolder.getView(R.id.me7)) != null) {
                Integer num = aweme.duration;
                int duration = 0;
                if (num != null && num.intValue() > 0) {
                    duration = num.intValue() / 1000;
                } else {
                    Music music = aweme.getMusic();
                    if (music != null) {
                        duration = music.getDuration();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 183);
                sb.append(LJ(duration));
                textView2.setText(StringBuilderCache.release(sb));
            }
            if (c2ItemViewHolder != null && (textView = (TextView) c2ItemViewHolder.getView(R.id.l9v)) != null) {
                User author = aweme.getAuthor();
                if (author == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                textView.setText(nickname);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("作者");
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    nickname2 = author2.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                String strRelease = StringBuilderCache.release(sb2);
                if (strRelease != null) {
                    str = strRelease;
                }
                textView.setContentDescription(str);
            }
            if (ListenAwemeLargeFontExperiment.LIZ() && c2ItemViewHolder != null) {
                TextView textView3 = (TextView) c2ItemViewHolder.getView(R.id.zkr);
                if (textView3 != null) {
                    ListenAwemeCommonExtKt.LJI(textView3, null, Float.valueOf(15.0f));
                }
                if (c2ItemViewHolder != null) {
                    TextView textView4 = (TextView) c2ItemViewHolder.getView(R.id.me7);
                    if (textView4 != null) {
                        ListenAwemeCommonExtKt.LJI(textView4, null, Float.valueOf(13.0f));
                    }
                    TextView textView5 = (TextView) c2ItemViewHolder.getView(R.id.l9v);
                    if (textView5 != null) {
                        ListenAwemeCommonExtKt.LJI(textView5, null, Float.valueOf(13.0f));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[PHI: r10
      0x0074: PHI (r10v6 java.lang.String) = (r10v0 java.lang.String), (r10v7 java.lang.String) binds: [B:59:0x0139, B:31:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a A[PHI: r10 r15
      0x007a: PHI (r10v5 java.lang.String) = (r10v1 java.lang.String), (r10v6 java.lang.String) binds: [B:62:0x013e, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x007a: PHI (r15v3 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String) binds: [B:62:0x013e, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013d A[PHI: r10
      0x013d: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:59:0x0139, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0142 A[PHI: r10 r15
      0x0142: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String) binds: [B:62:0x013e, B:35:0x007e, B:37:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String), (r15v3 java.lang.String) binds: [B:62:0x013e, B:35:0x007e, B:37:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r35, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r36) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeListCard.onClick(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }
}
