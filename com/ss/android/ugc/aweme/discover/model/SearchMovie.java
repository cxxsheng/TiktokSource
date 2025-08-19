package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SearchMovie implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("actor_info")
    public SearchActorInfo actorInfo;

    @SerializedName("cover_video")
    public Aweme aweme;

    @SerializedName("banner")
    public MovieBanner banner;

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("center_color")
    public String centerColor;

    @SerializedName("center_color_ratio")
    public Float centerColorRatio;

    @SerializedName("config")
    public Config config;
    public String docId = "";
    public int feedType;

    @SerializedName("movie")
    public Movie movie;

    @SerializedName("movie_module")
    public MovieModule movieModule;

    @SerializedName("movie_source")
    public List<MovieSource> movieSources;

    @SerializedName("name")
    public String name;
    public int rank;

    @SerializedName("type")
    public Integer videoType;

    public static final class Companion {
    }

    public final SearchActorInfo getActorInfo() {
        return this.actorInfo;
    }

    public final Config getConfig() {
        return this.config;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final int getFeedType() {
        return this.feedType;
    }

    public final Movie getMovie() {
        return this.movie;
    }

    public final MovieModule getMovieModule() {
        return this.movieModule;
    }

    public final List<MovieSource> getMovieSources() {
        return this.movieSources;
    }

    public final int getRank() {
        return this.rank;
    }

    public final Aweme getAweme() {
        Aweme aweme = this.aweme;
        if (aweme == null) {
            Config config = this.config;
            if (config != null) {
                return config.getAweme();
            }
            return null;
        }
        return aweme;
    }

    public final MovieBanner getBanner() {
        MovieBanner movieBanner = this.banner;
        if (movieBanner == null) {
            Config config = this.config;
            if (config != null) {
                return config.getBanner();
            }
            return null;
        }
        return movieBanner;
    }

    public final String getBgColor() {
        String str = this.bgColor;
        if (str == null) {
            Config config = this.config;
            if (config != null) {
                return config.getBgColor();
            }
            return null;
        }
        return str;
    }

    public final String getCenterColor() {
        String str = this.centerColor;
        if (str == null) {
            Config config = this.config;
            if (config != null) {
                return config.getCenterColor();
            }
            return null;
        }
        return str;
    }

    public final Float getCenterColorRatio() {
        Float f = this.centerColorRatio;
        if (f == null) {
            Config config = this.config;
            if (config != null) {
                return config.getCenterColorRatio();
            }
            return null;
        }
        return f;
    }

    public final String getName() {
        String str = this.name;
        if (str == null) {
            Config config = this.config;
            if (config != null) {
                return config.getName();
            }
            return null;
        }
        return str;
    }

    public final Integer getVideoType() {
        Integer num = this.videoType;
        if (num == null) {
            Config config = this.config;
            if (config != null) {
                return config.getVideoType();
            }
            return null;
        }
        return num;
    }

    public final void setActorInfo(SearchActorInfo searchActorInfo) {
        this.actorInfo = searchActorInfo;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setBanner(MovieBanner movieBanner) {
        this.banner = movieBanner;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setCenterColor(String str) {
        this.centerColor = str;
    }

    public final void setCenterColorRatio(Float f) {
        this.centerColorRatio = f;
    }

    public final void setConfig(Config config) {
        this.config = config;
    }

    public final void setFeedType(int i) {
        this.feedType = i;
    }

    public final void setMovie(Movie movie) {
        this.movie = movie;
    }

    public final void setMovieModule(MovieModule movieModule) {
        this.movieModule = movieModule;
    }

    public final void setMovieSources(List<MovieSource> list) {
        this.movieSources = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setVideoType(Integer num) {
        this.videoType = num;
    }

    public final void setDocId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.docId = str;
    }
}
