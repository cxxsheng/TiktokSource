package com.ss.ugc.aweme.pixelplastic;

import X.C2401531It2;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public abstract class PixelPlasticEnterFrom implements Parcelable, Serializable {
    public static final C2401531It2 Companion = new C2401531It2();
    public final boolean isFollow;
    public final String name;

    public final String getName() {
        return this.name;
    }

    public final boolean isFollow() {
        return this.isFollow;
    }

    /* loaded from: classes9.dex */
    public static final class AlbumAiUpload extends PixelPlasticEnterFrom {
        public static final AlbumAiUpload INSTANCE = new AlbumAiUpload();
        public static final Parcelable.Creator<AlbumAiUpload> CREATOR = new Parcelable.Creator<AlbumAiUpload>() { // from class: X.0Qgy
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.AlbumAiUpload[] newArray(int i) {
                return new PixelPlasticEnterFrom.AlbumAiUpload[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.AlbumAiUpload createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.AlbumAiUpload.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public AlbumAiUpload() {
            super("album_ai_upload", false, null);
        }
    }

    /* loaded from: classes32.dex */
    public static final class Composer extends PixelPlasticEnterFrom {
        public static final Composer INSTANCE = new Composer();
        public static final Parcelable.Creator<Composer> CREATOR = new Parcelable.Creator<Composer>() { // from class: X.0yps
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.Composer[] newArray(int i) {
                return new PixelPlasticEnterFrom.Composer[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.Composer createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.Composer.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public Composer() {
            super("composer", true, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class GeneralPost extends PixelPlasticEnterFrom {
        public static final GeneralPost INSTANCE = new GeneralPost();
        public static final Parcelable.Creator<GeneralPost> CREATOR = new Parcelable.Creator<GeneralPost>() { // from class: X.0GqN
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.GeneralPost[] newArray(int i) {
                return new PixelPlasticEnterFrom.GeneralPost[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.GeneralPost createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.GeneralPost.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public GeneralPost() {
            super("general_post", false, null);
        }
    }

    /* loaded from: classes22.dex */
    public static final class InnerFeedVideo extends PixelPlasticEnterFrom {
        public static final InnerFeedVideo INSTANCE = new InnerFeedVideo();
        public static final Parcelable.Creator<InnerFeedVideo> CREATOR = new Parcelable.Creator<InnerFeedVideo>() { // from class: X.0krm
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.InnerFeedVideo[] newArray(int i) {
                return new PixelPlasticEnterFrom.InnerFeedVideo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.InnerFeedVideo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.InnerFeedVideo.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public InnerFeedVideo() {
            super("inner_feed_video", true, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class InspireOldTemplate extends PixelPlasticEnterFrom {
        public static final InspireOldTemplate INSTANCE = new InspireOldTemplate();
        public static final Parcelable.Creator<InspireOldTemplate> CREATOR = new Parcelable.Creator<InspireOldTemplate>() { // from class: X.0Gf4
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.InspireOldTemplate[] newArray(int i) {
                return new PixelPlasticEnterFrom.InspireOldTemplate[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.InspireOldTemplate createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.InspireOldTemplate.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public InspireOldTemplate() {
            super("mv_list", false, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class InspireRecommend extends PixelPlasticEnterFrom {
        public static final InspireRecommend INSTANCE = new InspireRecommend();
        public static final Parcelable.Creator<InspireRecommend> CREATOR = new Parcelable.Creator<InspireRecommend>() { // from class: X.0Gf5
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.InspireRecommend[] newArray(int i) {
                return new PixelPlasticEnterFrom.InspireRecommend[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.InspireRecommend createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.InspireRecommend.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public InspireRecommend() {
            super("inspiration_tab", false, null);
        }
    }

    /* loaded from: classes24.dex */
    public static final class MEMORIESE extends PixelPlasticEnterFrom {
        public static final MEMORIESE INSTANCE = new MEMORIESE();
        public static final Parcelable.Creator<MEMORIESE> CREATOR = new Parcelable.Creator<MEMORIESE>() { // from class: X.0m6k
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MEMORIESE[] newArray(int i) {
                return new PixelPlasticEnterFrom.MEMORIESE[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MEMORIESE createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.MEMORIESE.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public MEMORIESE() {
            super("memoriese", false, null);
        }
    }

    /* loaded from: classes9.dex */
    public static final class MVTabAlbumAiUpload extends PixelPlasticEnterFrom {
        public static final MVTabAlbumAiUpload INSTANCE = new MVTabAlbumAiUpload();
        public static final Parcelable.Creator<MVTabAlbumAiUpload> CREATOR = new Parcelable.Creator<MVTabAlbumAiUpload>() { // from class: X.0Qgz
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MVTabAlbumAiUpload[] newArray(int i) {
                return new PixelPlasticEnterFrom.MVTabAlbumAiUpload[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MVTabAlbumAiUpload createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.MVTabAlbumAiUpload.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public MVTabAlbumAiUpload() {
            super("mv_tab_banner", false, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class MusicDetail extends PixelPlasticEnterFrom {
        public static final MusicDetail INSTANCE = new MusicDetail();
        public static final Parcelable.Creator<MusicDetail> CREATOR = new Parcelable.Creator<MusicDetail>() { // from class: X.0Gq1
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MusicDetail[] newArray(int i) {
                return new PixelPlasticEnterFrom.MusicDetail[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MusicDetail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.MusicDetail.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public MusicDetail() {
            super("music_detail", true, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class MusicOneClickFilm extends PixelPlasticEnterFrom {
        public static final MusicOneClickFilm INSTANCE = new MusicOneClickFilm();
        public static final Parcelable.Creator<MusicOneClickFilm> CREATOR = new Parcelable.Creator<MusicOneClickFilm>() { // from class: X.0Glr
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MusicOneClickFilm[] newArray(int i) {
                return new PixelPlasticEnterFrom.MusicOneClickFilm[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.MusicOneClickFilm createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.MusicOneClickFilm.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public MusicOneClickFilm() {
            super("music_ai_upload", false, null);
        }
    }

    /* loaded from: classes22.dex */
    public static final class PageAnchor extends PixelPlasticEnterFrom {
        public static final PageAnchor INSTANCE = new PageAnchor();
        public static final Parcelable.Creator<PageAnchor> CREATOR = new Parcelable.Creator<PageAnchor>() { // from class: X.0ksQ
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.PageAnchor[] newArray(int i) {
                return new PixelPlasticEnterFrom.PageAnchor[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.PageAnchor createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.PageAnchor.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public PageAnchor() {
            super("page_anchor", true, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class ProfileCollect extends PixelPlasticEnterFrom {
        public static final ProfileCollect INSTANCE = new ProfileCollect();
        public static final Parcelable.Creator<ProfileCollect> CREATOR = new Parcelable.Creator<ProfileCollect>() { // from class: X.0Gsr
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.ProfileCollect[] newArray(int i) {
                return new PixelPlasticEnterFrom.ProfileCollect[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.ProfileCollect createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.ProfileCollect.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public ProfileCollect() {
            super("profile_collect", true, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class PublishButton extends PixelPlasticEnterFrom {
        public static final PublishButton INSTANCE = new PublishButton();
        public static final Parcelable.Creator<PublishButton> CREATOR = new Parcelable.Creator<PublishButton>() { // from class: X.0Gls
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.PublishButton[] newArray(int i) {
                return new PixelPlasticEnterFrom.PublishButton[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.PublishButton createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.PublishButton.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public PublishButton() {
            super("fast_cross_trigger", true, null);
        }
    }

    /* loaded from: classes22.dex */
    public static final class PublishCard extends PixelPlasticEnterFrom {
        public static final PublishCard INSTANCE = new PublishCard();
        public static final Parcelable.Creator<PublishCard> CREATOR = new Parcelable.Creator<PublishCard>() { // from class: X.0kwH
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.PublishCard[] newArray(int i) {
                return new PixelPlasticEnterFrom.PublishCard[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.PublishCard createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.PublishCard.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public PublishCard() {
            super("publish_card", true, null);
        }
    }

    /* loaded from: classes46.dex */
    public static final class TemplateEdit extends PixelPlasticEnterFrom {
        public static final TemplateEdit INSTANCE = new TemplateEdit();
        public static final Parcelable.Creator<TemplateEdit> CREATOR = new Parcelable.Creator<TemplateEdit>() { // from class: X.1Dlh
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.TemplateEdit[] newArray(int i) {
                return new PixelPlasticEnterFrom.TemplateEdit[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.TemplateEdit createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.TemplateEdit.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public TemplateEdit() {
            super("template_edit", false, null);
        }
    }

    /* loaded from: classes46.dex */
    public static final class TestDetailPage extends PixelPlasticEnterFrom {
        public static final TestDetailPage INSTANCE = new TestDetailPage();
        public static final Parcelable.Creator<TestDetailPage> CREATOR = new Parcelable.Creator<TestDetailPage>() { // from class: X.1Dli
            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.TestDetailPage[] newArray(int i) {
                return new PixelPlasticEnterFrom.TestDetailPage[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PixelPlasticEnterFrom.TestDetailPage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PixelPlasticEnterFrom.TestDetailPage.INSTANCE;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public TestDetailPage() {
            super("test_detail_page", true, null);
        }
    }

    public PixelPlasticEnterFrom(String str, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this.name = str;
        this.isFollow = z;
    }
}
