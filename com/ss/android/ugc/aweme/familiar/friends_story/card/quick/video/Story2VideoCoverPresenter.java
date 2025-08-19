package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video;

import X.AbstractC1078480e3v;
import X.C1078470e3u;
import X.C1093580eSH;
import X.C1668510tPa;
import X.C987303mm;
import X.C991003nN;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2VideoCoverPresenter extends AbstractC1078480e3v {
    public SmartImageView n;
    public C1668510tPa o;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SCENE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SCENE[] $VALUES;
        public static final SCENE HIGH_RES;
        public static final SCENE LOW_RES;

        public static EnumEntries<SCENE> getEntries() {
            return $ENTRIES;
        }

        public static SCENE[] values() {
            return (SCENE[]) $VALUES.clone();
        }

        static {
            SCENE scene = new SCENE("HIGH_RES", 0);
            HIGH_RES = scene;
            SCENE scene2 = new SCENE("LOW_RES", 1);
            LOW_RES = scene2;
            SCENE[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static SCENE valueOf(String str) {
            return (SCENE) Enum.valueOf(SCENE.class, str);
        }

        public SCENE(String str, int i) {
        }
    }

    public final void showCover() {
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        if (!C1093580eSH.LIZIZ.LIZIZ().LIZLLL(this.j, this.h) && (smartImageView = this.n) != null && smartImageView.getVisibility() == 8 && (smartImageView2 = this.n) != null) {
            smartImageView2.setVisibility(0);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.o = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        System.currentTimeMillis();
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(X(SCENE.HIGH_RES));
        lightenImageRequestBuilderLIZJ.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLIZJ.LIZIZ = X(SCENE.LOW_RES);
        lightenImageRequestBuilderLIZJ.callerId("Story2VideoCoverPresenter");
        lightenImageRequestBuilderLIZJ.into(this.n);
        lightenImageRequestBuilderLIZJ.display();
        showCover();
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b3);
        if (C1093580eSH.LIZIZ.LIZIZ().LIZLLL(this.j, this.h) && (smartImageView = this.n) != null) {
            smartImageView.setVisibility(8);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1668510tPa c1668510tPa = this.o;
        if (c1668510tPa != null && (mutableLiveData2 = c1668510tPa.s) != null) {
            mutableLiveData2.observe(fragment, new C987303mm(new ALambdaS885S0100000_1(this, 115)));
        }
        C1668510tPa c1668510tPa2 = this.o;
        if (c1668510tPa2 != null && (mutableLiveData = c1668510tPa2.f3606t) != null) {
            mutableLiveData.observe(fragment, new C987303mm(new ALambdaS885S0100000_1(this, 116)));
        }
    }

    public final Uri X(SCENE scene) {
        Video video;
        UrlModel cover;
        List<String> urlList;
        String str;
        Video video2;
        UrlModel originCover;
        List<String> urlList2;
        int i = C991003nN.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Aweme aweme = this.j;
                if (aweme != null && (video2 = aweme.getVideo()) != null && (originCover = video2.getOriginCover()) != null && (urlList2 = originCover.getUrlList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                    if (str == null) {
                    }
                }
                str = "";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Aweme aweme2 = this.j;
            if (aweme2 != null && (video = aweme2.getVideo()) != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                if (str == null) {
                }
            }
            str = "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }
}
