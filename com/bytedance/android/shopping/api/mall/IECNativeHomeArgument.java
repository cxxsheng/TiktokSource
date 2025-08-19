package com.bytedance.android.shopping.api.mall;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class IECNativeHomeArgument implements Parcelable {
    public static final Parcelable.Creator<IECNativeHomeArgument> CREATOR = new Parcelable.Creator<IECNativeHomeArgument>() { // from class: X.0B09
        @Override // android.os.Parcelable.Creator
        public final IECNativeHomeArgument[] newArray(int i) {
            return new IECNativeHomeArgument[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IECNativeHomeArgument createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            boolean z4;
            Long lValueOf;
            boolean z5;
            Boolean boolValueOf4;
            boolean z6;
            boolean z7;
            Boolean boolValueOf5;
            boolean z8;
            boolean z9;
            boolean z10;
            Integer numValueOf2;
            boolean z11;
            boolean z12;
            Boolean boolValueOf6;
            Long lValueOf2;
            boolean z13;
            Boolean boolValueOf7;
            Integer numValueOf3;
            boolean z14;
            boolean z15;
            Integer numValueOf4;
            boolean z16;
            boolean z17;
            LinkedHashMap linkedHashMap;
            boolean z18;
            LinkedHashMap linkedHashMap2;
            boolean z19;
            boolean z20;
            boolean z21;
            boolean z22;
            Long lValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf4 = Boolean.valueOf(z5);
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolValueOf5 = Boolean.valueOf(z7);
            }
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (parcel.readInt() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String string2 = parcel.readString();
            long j = parcel.readLong();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            int i3 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolValueOf6 = Boolean.valueOf(z12);
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                boolValueOf7 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolValueOf7 = Boolean.valueOf(z13);
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (parcel.readInt() != 0) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i6 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            int i8 = parcel.readInt();
            int i9 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i10 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (parcel.readInt() != 0) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (parcel.readInt() != 0) {
                z21 = true;
            } else {
                z21 = false;
            }
            if (parcel.readInt() != 0) {
                z22 = true;
            } else {
                z22 = false;
            }
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            return new IECNativeHomeArgument(string, numValueOf, boolValueOf, boolValueOf2, boolValueOf3, z4, lValueOf, boolValueOf4, z6, i, i2, boolValueOf5, z8, z9, z10, string2, j, string3, string4, numValueOf2, i3, z11, boolValueOf6, lValueOf2, boolValueOf7, numValueOf3, string5, z14, i4, i5, z15, numValueOf4, z16, z17, linkedHashMap, i8, i9, z18, linkedHashMap2, string6, z19, z20, z21, z22, string7, lValueOf3);
        }
    };
    public final Integer bottomTabHeight;
    public final String bundleConfigUrl;
    public final Boolean bundlePreloaded;
    public final String dataEngineTag;
    public final boolean disableBuiltin;
    public final boolean enableBackground;
    public final boolean enableCorrectShowReport;
    public final boolean enableEngineParentControl;
    public final boolean enableFirstScreenStraightOut;
    public final boolean enableLoadGeckoInThread;
    public final boolean enableMallFpsOpt;
    public final boolean enableTopBar;
    public final boolean exposureEventAsyncReport;
    public final String geckoChannel;
    public final Boolean geckoExist;
    public final Map<String, String> grassParams;
    public final boolean isTopTabPage;
    public final Map<String, String> landingInfo;
    public final Integer lastActionLen;
    public final Long leaveTimeout;
    public final Boolean liveSmoothEnter;
    public final Integer loadMoreRangeSize;
    public final boolean mallFPSMonitorAfterFirstScreen;
    public final int mallScrollTimeInterval;
    public final int mallStraightOutSync;
    public final boolean mallUpdateSuggestWorldByLynxCard;
    public final int naMallPreloadStrategy;
    public final Long naOfflineVersion;
    public final Boolean needLeaveRefresh;
    public final boolean needRefreshPage;
    public final Boolean needReportLastAction;
    public final String optForRebuildId;
    public final int pageCardDelayInit;
    public final long pageCardDynamicParamTimeout;
    public final String pageCardSchema;
    public final int panelTopOffset;
    public String preloadTemplateConfig;
    public final Long rebuildTime;
    public final Boolean refreshEnable;
    public final int renderThreadStrategy;
    public final Integer reportSlardar;
    public final String sceneID;
    public final boolean shouldCheckECPlugin;
    public final boolean showHalfMallBar;
    public final int topBarPreloadStrategy;
    public final Boolean videoSmoothEnter;

    public final IECNativeHomeArgument copy(String str, Integer num, Boolean bool, Boolean bool2, Boolean bool3, boolean z, Long l, Boolean bool4, boolean z2, int i, int i2, Boolean bool5, boolean z3, boolean z4, boolean z5, String dataEngineTag, long j, String str2, String str3, Integer num2, int i3, boolean z6, Boolean bool6, Long l2, Boolean bool7, Integer num3, String sceneID, boolean z7, int i4, int i5, boolean z8, Integer num4, boolean z9, boolean z10, Map<String, String> map, int i6, int i7, boolean z11, Map<String, String> map2, String str4, boolean z12, boolean z13, boolean z14, boolean z15, String str5, Long l3) {
        Intrinsics.checkNotNullParameter(dataEngineTag, "dataEngineTag");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        return new IECNativeHomeArgument(str, num, bool, bool2, bool3, z, l, bool4, z2, i, i2, bool5, z3, z4, z5, dataEngineTag, j, str2, str3, num2, i3, z6, bool6, l2, bool7, num3, sceneID, z7, i4, i5, z8, num4, z9, z10, map, i6, i7, z11, map2, str4, z12, z13, z14, z15, str5, l3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IECNativeHomeArgument)) {
            return false;
        }
        IECNativeHomeArgument iECNativeHomeArgument = (IECNativeHomeArgument) obj;
        return Intrinsics.areEqual(this.bundleConfigUrl, iECNativeHomeArgument.bundleConfigUrl) && Intrinsics.areEqual(this.loadMoreRangeSize, iECNativeHomeArgument.loadMoreRangeSize) && Intrinsics.areEqual(this.videoSmoothEnter, iECNativeHomeArgument.videoSmoothEnter) && Intrinsics.areEqual(this.liveSmoothEnter, iECNativeHomeArgument.liveSmoothEnter) && Intrinsics.areEqual(this.bundlePreloaded, iECNativeHomeArgument.bundlePreloaded) && this.disableBuiltin == iECNativeHomeArgument.disableBuiltin && Intrinsics.areEqual(this.naOfflineVersion, iECNativeHomeArgument.naOfflineVersion) && Intrinsics.areEqual(this.geckoExist, iECNativeHomeArgument.geckoExist) && this.isTopTabPage == iECNativeHomeArgument.isTopTabPage && this.panelTopOffset == iECNativeHomeArgument.panelTopOffset && this.topBarPreloadStrategy == iECNativeHomeArgument.topBarPreloadStrategy && Intrinsics.areEqual(this.refreshEnable, iECNativeHomeArgument.refreshEnable) && this.shouldCheckECPlugin == iECNativeHomeArgument.shouldCheckECPlugin && this.enableFirstScreenStraightOut == iECNativeHomeArgument.enableFirstScreenStraightOut && this.enableCorrectShowReport == iECNativeHomeArgument.enableCorrectShowReport && Intrinsics.areEqual(this.dataEngineTag, iECNativeHomeArgument.dataEngineTag) && this.pageCardDynamicParamTimeout == iECNativeHomeArgument.pageCardDynamicParamTimeout && Intrinsics.areEqual(this.pageCardSchema, iECNativeHomeArgument.pageCardSchema) && Intrinsics.areEqual(this.preloadTemplateConfig, iECNativeHomeArgument.preloadTemplateConfig) && Intrinsics.areEqual(this.reportSlardar, iECNativeHomeArgument.reportSlardar) && this.renderThreadStrategy == iECNativeHomeArgument.renderThreadStrategy && this.enableEngineParentControl == iECNativeHomeArgument.enableEngineParentControl && Intrinsics.areEqual(this.needLeaveRefresh, iECNativeHomeArgument.needLeaveRefresh) && Intrinsics.areEqual(this.leaveTimeout, iECNativeHomeArgument.leaveTimeout) && Intrinsics.areEqual(this.needReportLastAction, iECNativeHomeArgument.needReportLastAction) && Intrinsics.areEqual(this.lastActionLen, iECNativeHomeArgument.lastActionLen) && Intrinsics.areEqual(this.sceneID, iECNativeHomeArgument.sceneID) && this.needRefreshPage == iECNativeHomeArgument.needRefreshPage && this.mallScrollTimeInterval == iECNativeHomeArgument.mallScrollTimeInterval && this.mallStraightOutSync == iECNativeHomeArgument.mallStraightOutSync && this.mallUpdateSuggestWorldByLynxCard == iECNativeHomeArgument.mallUpdateSuggestWorldByLynxCard && Intrinsics.areEqual(this.bottomTabHeight, iECNativeHomeArgument.bottomTabHeight) && this.mallFPSMonitorAfterFirstScreen == iECNativeHomeArgument.mallFPSMonitorAfterFirstScreen && this.enableMallFpsOpt == iECNativeHomeArgument.enableMallFpsOpt && Intrinsics.areEqual(this.grassParams, iECNativeHomeArgument.grassParams) && this.pageCardDelayInit == iECNativeHomeArgument.pageCardDelayInit && this.naMallPreloadStrategy == iECNativeHomeArgument.naMallPreloadStrategy && this.exposureEventAsyncReport == iECNativeHomeArgument.exposureEventAsyncReport && Intrinsics.areEqual(this.landingInfo, iECNativeHomeArgument.landingInfo) && Intrinsics.areEqual(this.geckoChannel, iECNativeHomeArgument.geckoChannel) && this.enableTopBar == iECNativeHomeArgument.enableTopBar && this.enableBackground == iECNativeHomeArgument.enableBackground && this.showHalfMallBar == iECNativeHomeArgument.showHalfMallBar && this.enableLoadGeckoInThread == iECNativeHomeArgument.enableLoadGeckoInThread && Intrinsics.areEqual(this.optForRebuildId, iECNativeHomeArgument.optForRebuildId) && Intrinsics.areEqual(this.rebuildTime, iECNativeHomeArgument.rebuildTime);
    }

    public int hashCode() {
        String str = this.bundleConfigUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.loadMoreRangeSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.videoSmoothEnter;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.liveSmoothEnter;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.bundlePreloaded;
        int iHashCode5 = (((iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + (this.disableBuiltin ? 1231 : 1237)) * 31;
        Long l = this.naOfflineVersion;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool4 = this.geckoExist;
        int iHashCode7 = (((((((iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31) + (this.isTopTabPage ? 1231 : 1237)) * 31) + this.panelTopOffset) * 31) + this.topBarPreloadStrategy) * 31;
        Boolean bool5 = this.refreshEnable;
        int iHashCode8 = (((((((((iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31) + (this.shouldCheckECPlugin ? 1231 : 1237)) * 31) + (this.enableFirstScreenStraightOut ? 1231 : 1237)) * 31) + (this.enableCorrectShowReport ? 1231 : 1237)) * 31) + this.dataEngineTag.hashCode()) * 31;
        long j = this.pageCardDynamicParamTimeout;
        int i = (iHashCode8 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.pageCardSchema;
        int iHashCode9 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preloadTemplateConfig;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.reportSlardar;
        int iHashCode11 = (((((iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.renderThreadStrategy) * 31) + (this.enableEngineParentControl ? 1231 : 1237)) * 31;
        Boolean bool6 = this.needLeaveRefresh;
        int iHashCode12 = (iHashCode11 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l2 = this.leaveTimeout;
        int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool7 = this.needReportLastAction;
        int iHashCode14 = (iHashCode13 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Integer num3 = this.lastActionLen;
        int iHashCode15 = (((((((((((iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.sceneID.hashCode()) * 31) + (this.needRefreshPage ? 1231 : 1237)) * 31) + this.mallScrollTimeInterval) * 31) + this.mallStraightOutSync) * 31) + (this.mallUpdateSuggestWorldByLynxCard ? 1231 : 1237)) * 31;
        Integer num4 = this.bottomTabHeight;
        int iHashCode16 = (((((iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31) + (this.mallFPSMonitorAfterFirstScreen ? 1231 : 1237)) * 31) + (this.enableMallFpsOpt ? 1231 : 1237)) * 31;
        Map<String, String> map = this.grassParams;
        int iHashCode17 = (((((((iHashCode16 + (map == null ? 0 : map.hashCode())) * 31) + this.pageCardDelayInit) * 31) + this.naMallPreloadStrategy) * 31) + (this.exposureEventAsyncReport ? 1231 : 1237)) * 31;
        Map<String, String> map2 = this.landingInfo;
        int iHashCode18 = (iHashCode17 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str4 = this.geckoChannel;
        int iHashCode19 = (((((((((iHashCode18 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.enableTopBar ? 1231 : 1237)) * 31) + (this.enableBackground ? 1231 : 1237)) * 31) + (this.showHalfMallBar ? 1231 : 1237)) * 31) + (this.enableLoadGeckoInThread ? 1231 : 1237)) * 31;
        String str5 = this.optForRebuildId;
        int iHashCode20 = (iHashCode19 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l3 = this.rebuildTime;
        return iHashCode20 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        return "IECNativeHomeArgument(bundleConfigUrl=" + this.bundleConfigUrl + ", loadMoreRangeSize=" + this.loadMoreRangeSize + ", videoSmoothEnter=" + this.videoSmoothEnter + ", liveSmoothEnter=" + this.liveSmoothEnter + ", bundlePreloaded=" + this.bundlePreloaded + ", disableBuiltin=" + this.disableBuiltin + ", naOfflineVersion=" + this.naOfflineVersion + ", geckoExist=" + this.geckoExist + ", isTopTabPage=" + this.isTopTabPage + ", panelTopOffset=" + this.panelTopOffset + ", topBarPreloadStrategy=" + this.topBarPreloadStrategy + ", refreshEnable=" + this.refreshEnable + ", shouldCheckECPlugin=" + this.shouldCheckECPlugin + ", enableFirstScreenStraightOut=" + this.enableFirstScreenStraightOut + ", enableCorrectShowReport=" + this.enableCorrectShowReport + ", dataEngineTag=" + this.dataEngineTag + ", pageCardDynamicParamTimeout=" + this.pageCardDynamicParamTimeout + ", pageCardSchema=" + this.pageCardSchema + ", preloadTemplateConfig=" + this.preloadTemplateConfig + ", reportSlardar=" + this.reportSlardar + ", renderThreadStrategy=" + this.renderThreadStrategy + ", enableEngineParentControl=" + this.enableEngineParentControl + ", needLeaveRefresh=" + this.needLeaveRefresh + ", leaveTimeout=" + this.leaveTimeout + ", needReportLastAction=" + this.needReportLastAction + ", lastActionLen=" + this.lastActionLen + ", sceneID=" + this.sceneID + ", needRefreshPage=" + this.needRefreshPage + ", mallScrollTimeInterval=" + this.mallScrollTimeInterval + ", mallStraightOutSync=" + this.mallStraightOutSync + ", mallUpdateSuggestWorldByLynxCard=" + this.mallUpdateSuggestWorldByLynxCard + ", bottomTabHeight=" + this.bottomTabHeight + ", mallFPSMonitorAfterFirstScreen=" + this.mallFPSMonitorAfterFirstScreen + ", enableMallFpsOpt=" + this.enableMallFpsOpt + ", grassParams=" + this.grassParams + ", pageCardDelayInit=" + this.pageCardDelayInit + ", naMallPreloadStrategy=" + this.naMallPreloadStrategy + ", exposureEventAsyncReport=" + this.exposureEventAsyncReport + ", landingInfo=" + this.landingInfo + ", geckoChannel=" + this.geckoChannel + ", enableTopBar=" + this.enableTopBar + ", enableBackground=" + this.enableBackground + ", showHalfMallBar=" + this.showHalfMallBar + ", enableLoadGeckoInThread=" + this.enableLoadGeckoInThread + ", optForRebuildId=" + this.optForRebuildId + ", rebuildTime=" + this.rebuildTime + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bundleConfigUrl);
        Integer num = this.loadMoreRangeSize;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.videoSmoothEnter;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.liveSmoothEnter;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.bundlePreloaded;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.disableBuiltin ? 1 : 0);
        Long l = this.naOfflineVersion;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Boolean bool4 = this.geckoExist;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isTopTabPage ? 1 : 0);
        dest.writeInt(this.panelTopOffset);
        dest.writeInt(this.topBarPreloadStrategy);
        Boolean bool5 = this.refreshEnable;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.shouldCheckECPlugin ? 1 : 0);
        dest.writeInt(this.enableFirstScreenStraightOut ? 1 : 0);
        dest.writeInt(this.enableCorrectShowReport ? 1 : 0);
        dest.writeString(this.dataEngineTag);
        dest.writeLong(this.pageCardDynamicParamTimeout);
        dest.writeString(this.pageCardSchema);
        dest.writeString(this.preloadTemplateConfig);
        Integer num2 = this.reportSlardar;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.renderThreadStrategy);
        dest.writeInt(this.enableEngineParentControl ? 1 : 0);
        Boolean bool6 = this.needLeaveRefresh;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Long l2 = this.leaveTimeout;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Boolean bool7 = this.needReportLastAction;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        Integer num3 = this.lastActionLen;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.sceneID);
        dest.writeInt(this.needRefreshPage ? 1 : 0);
        dest.writeInt(this.mallScrollTimeInterval);
        dest.writeInt(this.mallStraightOutSync);
        dest.writeInt(this.mallUpdateSuggestWorldByLynxCard ? 1 : 0);
        Integer num4 = this.bottomTabHeight;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeInt(this.mallFPSMonitorAfterFirstScreen ? 1 : 0);
        dest.writeInt(this.enableMallFpsOpt ? 1 : 0);
        Map<String, String> map = this.grassParams;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeInt(this.pageCardDelayInit);
        dest.writeInt(this.naMallPreloadStrategy);
        dest.writeInt(this.exposureEventAsyncReport ? 1 : 0);
        Map<String, String> map2 = this.landingInfo;
        if (map2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                dest.writeString(entry2.getKey());
                dest.writeString(entry2.getValue());
            }
        }
        dest.writeString(this.geckoChannel);
        dest.writeInt(this.enableTopBar ? 1 : 0);
        dest.writeInt(this.enableBackground ? 1 : 0);
        dest.writeInt(this.showHalfMallBar ? 1 : 0);
        dest.writeInt(this.enableLoadGeckoInThread ? 1 : 0);
        dest.writeString(this.optForRebuildId);
        Long l3 = this.rebuildTime;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
    }

    public final Integer getBottomTabHeight() {
        return this.bottomTabHeight;
    }

    public final String getBundleConfigUrl() {
        return this.bundleConfigUrl;
    }

    public final Boolean getBundlePreloaded() {
        return this.bundlePreloaded;
    }

    public final String getDataEngineTag() {
        return this.dataEngineTag;
    }

    public final boolean getDisableBuiltin() {
        return this.disableBuiltin;
    }

    public final boolean getEnableBackground() {
        return this.enableBackground;
    }

    public final boolean getEnableCorrectShowReport() {
        return this.enableCorrectShowReport;
    }

    public final boolean getEnableEngineParentControl() {
        return this.enableEngineParentControl;
    }

    public final boolean getEnableFirstScreenStraightOut() {
        return this.enableFirstScreenStraightOut;
    }

    public final boolean getEnableLoadGeckoInThread() {
        return this.enableLoadGeckoInThread;
    }

    public final boolean getEnableMallFpsOpt() {
        return this.enableMallFpsOpt;
    }

    public final boolean getEnableTopBar() {
        return this.enableTopBar;
    }

    public final boolean getExposureEventAsyncReport() {
        return this.exposureEventAsyncReport;
    }

    public final String getGeckoChannel() {
        return this.geckoChannel;
    }

    public final Boolean getGeckoExist() {
        return this.geckoExist;
    }

    public final Map<String, String> getGrassParams() {
        return this.grassParams;
    }

    public final Map<String, String> getLandingInfo() {
        return this.landingInfo;
    }

    public final Integer getLastActionLen() {
        return this.lastActionLen;
    }

    public final Long getLeaveTimeout() {
        return this.leaveTimeout;
    }

    public final Boolean getLiveSmoothEnter() {
        return this.liveSmoothEnter;
    }

    public final Integer getLoadMoreRangeSize() {
        return this.loadMoreRangeSize;
    }

    public final boolean getMallFPSMonitorAfterFirstScreen() {
        return this.mallFPSMonitorAfterFirstScreen;
    }

    public final int getMallScrollTimeInterval() {
        return this.mallScrollTimeInterval;
    }

    public final int getMallStraightOutSync() {
        return this.mallStraightOutSync;
    }

    public final boolean getMallUpdateSuggestWorldByLynxCard() {
        return this.mallUpdateSuggestWorldByLynxCard;
    }

    public final int getNaMallPreloadStrategy() {
        return this.naMallPreloadStrategy;
    }

    public final Long getNaOfflineVersion() {
        return this.naOfflineVersion;
    }

    public final Boolean getNeedLeaveRefresh() {
        return this.needLeaveRefresh;
    }

    public final boolean getNeedRefreshPage() {
        return this.needRefreshPage;
    }

    public final Boolean getNeedReportLastAction() {
        return this.needReportLastAction;
    }

    public final String getOptForRebuildId() {
        return this.optForRebuildId;
    }

    public final int getPageCardDelayInit() {
        return this.pageCardDelayInit;
    }

    public final long getPageCardDynamicParamTimeout() {
        return this.pageCardDynamicParamTimeout;
    }

    public final String getPageCardSchema() {
        return this.pageCardSchema;
    }

    public final int getPanelTopOffset() {
        return this.panelTopOffset;
    }

    public final String getPreloadTemplateConfig() {
        return this.preloadTemplateConfig;
    }

    public final Long getRebuildTime() {
        return this.rebuildTime;
    }

    public final Boolean getRefreshEnable() {
        return this.refreshEnable;
    }

    public final int getRenderThreadStrategy() {
        return this.renderThreadStrategy;
    }

    public final Integer getReportSlardar() {
        return this.reportSlardar;
    }

    public final String getSceneID() {
        return this.sceneID;
    }

    public final boolean getShouldCheckECPlugin() {
        return this.shouldCheckECPlugin;
    }

    public final boolean getShowHalfMallBar() {
        return this.showHalfMallBar;
    }

    public final int getTopBarPreloadStrategy() {
        return this.topBarPreloadStrategy;
    }

    public final Boolean getVideoSmoothEnter() {
        return this.videoSmoothEnter;
    }

    public final boolean isTopTabPage() {
        return this.isTopTabPage;
    }

    public final void setPreloadTemplateConfig(String str) {
        this.preloadTemplateConfig = str;
    }

    public IECNativeHomeArgument(String str, Integer num, Boolean bool, Boolean bool2, Boolean bool3, boolean z, Long l, Boolean bool4, boolean z2, int i, int i2, Boolean bool5, boolean z3, boolean z4, boolean z5, String dataEngineTag, long j, String str2, String str3, Integer num2, int i3, boolean z6, Boolean bool6, Long l2, Boolean bool7, Integer num3, String sceneID, boolean z7, int i4, int i5, boolean z8, Integer num4, boolean z9, boolean z10, Map<String, String> map, int i6, int i7, boolean z11, Map<String, String> map2, String str4, boolean z12, boolean z13, boolean z14, boolean z15, String str5, Long l3) {
        Intrinsics.checkNotNullParameter(dataEngineTag, "dataEngineTag");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.bundleConfigUrl = str;
        this.loadMoreRangeSize = num;
        this.videoSmoothEnter = bool;
        this.liveSmoothEnter = bool2;
        this.bundlePreloaded = bool3;
        this.disableBuiltin = z;
        this.naOfflineVersion = l;
        this.geckoExist = bool4;
        this.isTopTabPage = z2;
        this.panelTopOffset = i;
        this.topBarPreloadStrategy = i2;
        this.refreshEnable = bool5;
        this.shouldCheckECPlugin = z3;
        this.enableFirstScreenStraightOut = z4;
        this.enableCorrectShowReport = z5;
        this.dataEngineTag = dataEngineTag;
        this.pageCardDynamicParamTimeout = j;
        this.pageCardSchema = str2;
        this.preloadTemplateConfig = str3;
        this.reportSlardar = num2;
        this.renderThreadStrategy = i3;
        this.enableEngineParentControl = z6;
        this.needLeaveRefresh = bool6;
        this.leaveTimeout = l2;
        this.needReportLastAction = bool7;
        this.lastActionLen = num3;
        this.sceneID = sceneID;
        this.needRefreshPage = z7;
        this.mallScrollTimeInterval = i4;
        this.mallStraightOutSync = i5;
        this.mallUpdateSuggestWorldByLynxCard = z8;
        this.bottomTabHeight = num4;
        this.mallFPSMonitorAfterFirstScreen = z9;
        this.enableMallFpsOpt = z10;
        this.grassParams = map;
        this.pageCardDelayInit = i6;
        this.naMallPreloadStrategy = i7;
        this.exposureEventAsyncReport = z11;
        this.landingInfo = map2;
        this.geckoChannel = str4;
        this.enableTopBar = z12;
        this.enableBackground = z13;
        this.showHalfMallBar = z14;
        this.enableLoadGeckoInThread = z15;
        this.optForRebuildId = str5;
        this.rebuildTime = l3;
    }
}
