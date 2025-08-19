package com.ss.android.ugc.aweme.sticker.view.internal.search;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class SearchPropMobEvent {

    /* loaded from: classes44.dex */
    public static final class TrendingShow extends SearchPropMobEvent {
        public final Object[] LIZ() {
            return new Object[]{null, null, null, null, null, null};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TrendingShow) {
                return CheckNpe.checkEqual(((TrendingShow) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final String getEnterFrom() {
            return null;
        }

        public final String getImprId() {
            return null;
        }

        public final String getSearchPosition() {
            return null;
        }

        public final String getSugSessionId() {
            return null;
        }

        public final String getWordsNum() {
            return null;
        }

        public final String getWordsSource() {
            return null;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SearchPropMobEvent$TrendingShow:%s,%s,%s,%s,%s,%s", LIZ());
        }
    }

    /* loaded from: classes44.dex */
    public static final class TrendingWordsClick extends SearchPropMobEvent {
        public final Object[] LIZ() {
            return new Object[]{null, null, null, null, null, null, null, null, null, null};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TrendingWordsClick) {
                return CheckNpe.checkEqual(((TrendingWordsClick) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final String getEnterFrom() {
            return null;
        }

        public final String getGroupId() {
            return null;
        }

        public final String getImprId() {
            return null;
        }

        public final String getQueryID() {
            return null;
        }

        public final String getRawQuery() {
            return null;
        }

        public final String getSearchPosition() {
            return null;
        }

        public final String getSugSessionId() {
            return null;
        }

        public final String getWordsContent() {
            return null;
        }

        public final String getWordsPosition() {
            return null;
        }

        public final String getWordsSource() {
            return null;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SearchPropMobEvent$TrendingWordsClick:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }
    }

    /* loaded from: classes44.dex */
    public static final class TrendingWordsShow extends SearchPropMobEvent {
        public final Object[] LIZ() {
            return new Object[]{null, null, null, null, null, null, null, null, null, null};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TrendingWordsShow) {
                return CheckNpe.checkEqual(((TrendingWordsShow) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final String getEnterFrom() {
            return null;
        }

        public final String getGroupId() {
            return null;
        }

        public final String getImprId() {
            return null;
        }

        public final String getQueryID() {
            return null;
        }

        public final String getRawQuery() {
            return null;
        }

        public final String getSearchPosition() {
            return null;
        }

        public final String getSugSessionId() {
            return null;
        }

        public final String getWordsContent() {
            return null;
        }

        public final String getWordsPosition() {
            return null;
        }

        public final String getWordsSource() {
            return null;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SearchPropMobEvent$TrendingWordsShow:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }
    }

    /* loaded from: classes11.dex */
    public static final class GenericEffectShow extends SearchPropMobEvent {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final GenericEffectPanelModel LIZLLL;
        public final int LJ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GenericEffectShow) {
                return CheckNpe.checkEqual(((GenericEffectShow) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SearchPropMobEvent$GenericEffectShow:%s,%s,%s,%s,%s", LIZ());
        }

        public final GenericEffectPanelModel getEffect() {
            return this.LIZLLL;
        }

        public final int getIndex() {
            return this.LJ;
        }

        public final String getPanelUnfold() {
            return this.LIZJ;
        }

        public final String getSearchId() {
            return this.LIZIZ;
        }

        public final String getSearchMethod() {
            return this.LIZ;
        }

        public GenericEffectShow(String searchMethod, String searchId, String panelUnfold, GenericEffectPanelModel effect, int i) {
            Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
            Intrinsics.checkNotNullParameter(effect, "effect");
            this.LIZ = searchMethod;
            this.LIZIZ = searchId;
            this.LIZJ = panelUnfold;
            this.LIZLLL = effect;
            this.LJ = i;
        }
    }

    public static final class GuessTagTrendingWordsClick extends SearchPropMobEvent {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final long LIZLLL;
        public final String LJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GuessTagTrendingWordsClick)) {
                return false;
            }
            GuessTagTrendingWordsClick guessTagTrendingWordsClick = (GuessTagTrendingWordsClick) obj;
            return Intrinsics.areEqual(this.LIZ, guessTagTrendingWordsClick.LIZ) && Intrinsics.areEqual(this.LIZIZ, guessTagTrendingWordsClick.LIZIZ) && Intrinsics.areEqual(this.LIZJ, guessTagTrendingWordsClick.LIZJ) && this.LIZLLL == guessTagTrendingWordsClick.LIZLLL && Intrinsics.areEqual(this.LJ, guessTagTrendingWordsClick.LJ);
        }

        public final int hashCode() {
            int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
            long j = this.LIZLLL;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            String str = this.LJ;
            return i + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuessTagTrendingWordsClick(wordPosition=");
            sb.append(this.LIZ);
            sb.append(", wordName=");
            sb.append(this.LIZIZ);
            sb.append(", panelUnfold=");
            sb.append(this.LIZJ);
            sb.append(", groupId=");
            sb.append(this.LIZLLL);
            sb.append(", imprId=");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final long getGroupId() {
            return this.LIZLLL;
        }

        public final String getImprId() {
            return this.LJ;
        }

        public GuessTagTrendingWordsClick(String wordPosition, String wordName, String panelUnfold, long j, String str) {
            Intrinsics.checkNotNullParameter(wordPosition, "wordPosition");
            Intrinsics.checkNotNullParameter(wordName, "wordName");
            Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
            this.LIZ = wordPosition;
            this.LIZIZ = wordName;
            this.LIZJ = panelUnfold;
            this.LIZLLL = j;
            this.LJ = str;
        }
    }

    public static final class GuessTagTrendingWordsShow extends SearchPropMobEvent {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final long LIZLLL;
        public final String LJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GuessTagTrendingWordsShow)) {
                return false;
            }
            GuessTagTrendingWordsShow guessTagTrendingWordsShow = (GuessTagTrendingWordsShow) obj;
            return Intrinsics.areEqual(this.LIZ, guessTagTrendingWordsShow.LIZ) && Intrinsics.areEqual(this.LIZIZ, guessTagTrendingWordsShow.LIZIZ) && Intrinsics.areEqual(this.LIZJ, guessTagTrendingWordsShow.LIZJ) && this.LIZLLL == guessTagTrendingWordsShow.LIZLLL && Intrinsics.areEqual(this.LJ, guessTagTrendingWordsShow.LJ);
        }

        public final int hashCode() {
            int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
            long j = this.LIZLLL;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            String str = this.LJ;
            return i + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuessTagTrendingWordsShow(wordPosition=");
            sb.append(this.LIZ);
            sb.append(", wordName=");
            sb.append(this.LIZIZ);
            sb.append(", panelUnfold=");
            sb.append(this.LIZJ);
            sb.append(", groupId=");
            sb.append(this.LIZLLL);
            sb.append(", imprId=");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final long getGroupId() {
            return this.LIZLLL;
        }

        public final String getImprId() {
            return this.LJ;
        }

        public GuessTagTrendingWordsShow(String wordPosition, String wordName, String panelUnfold, long j, String str) {
            Intrinsics.checkNotNullParameter(wordPosition, "wordPosition");
            Intrinsics.checkNotNullParameter(wordName, "wordName");
            Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
            this.LIZ = wordPosition;
            this.LIZIZ = wordName;
            this.LIZJ = panelUnfold;
            this.LIZLLL = j;
            this.LJ = str;
        }
    }

    public static final class PropSearchSugSuccess extends SearchPropMobEvent {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PropSearchSugSuccess) {
                return CheckNpe.checkEqual(((PropSearchSugSuccess) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("SearchPropMobEvent$PropSearchSugSuccess:%s,%s,%s,%s", LIZ());
        }

        public final String getDuration() {
            return this.LIZIZ;
        }

        public final String getListCount() {
            return this.LIZJ;
        }

        public final String getQueryID() {
            return this.LIZLLL;
        }

        public final String getStatus() {
            return this.LIZ;
        }

        public PropSearchSugSuccess(String status, String duration, String listCount, String queryID) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(listCount, "listCount");
            Intrinsics.checkNotNullParameter(queryID, "queryID");
            this.LIZ = status;
            this.LIZIZ = duration;
            this.LIZJ = listCount;
            this.LIZLLL = queryID;
        }
    }
}
