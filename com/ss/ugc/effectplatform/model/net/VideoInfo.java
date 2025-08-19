package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class VideoInfo implements Serializable {
    public UrlStruct AiCover;
    public UrlStruct AnimatedCover;
    public List<BigThumb> BigThumbs;
    public List<BitrateStruct> BitrateInfos;
    public UrlStruct BlurCover;
    public UrlStruct CaptionDownloadAddr;
    public Long CdnUrlExpired;
    public String CodecType;
    public Integer ContentType;
    public VideoControlStruct ControlInfo;
    public UrlStruct Cover;
    public Double CoverTsp;
    public UrlStruct DownloadAddr;
    public UrlStruct DownloadSuffixLogoAddr;
    public Integer Duration;
    public UrlStruct DynamicCover;
    public FakeHorizontalStruct FakeHorizontalInfo;
    public Boolean HasWatermark;
    public Integer Height;
    public Integer HorizontalType;
    public String Id;
    public Boolean IsCallBack;
    public Integer IsLongVideo;
    public Map<String, UrlStruct> MiscDownloadAddrs;
    public String MiscDownloadAddrsStr;
    public Boolean NeedSetToken;
    public UrlStruct NewDownloadAddr;
    public UrlStruct OptimizedCover;
    public UrlStruct OriginCover;
    public UrlStruct PlayAddr;
    public UrlStruct PlayAddrByteVC1;
    public UrlStruct PlayAddrH264;
    public UrlStruct PlayAddrH265;
    public UrlStruct PlayAddrLowbr;
    public String Ratio;
    public UrlStruct ResetCover;
    public Double TrailerStartTime;
    public UrlStruct UIAlikeDownloadAddr;
    public Boolean UseStaticCover;
    public String VideoModel;
    public Integer Width;
    public String meta;

    public VideoInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public VideoInfo(String str, Integer num, Integer num2, Integer num3, String str2, Boolean bool, UrlStruct urlStruct, UrlStruct urlStruct2, List<BitrateStruct> list, UrlStruct urlStruct3, UrlStruct urlStruct4, UrlStruct urlStruct5, UrlStruct urlStruct6, UrlStruct urlStruct7, UrlStruct urlStruct8, UrlStruct urlStruct9, UrlStruct urlStruct10, String str3, UrlStruct urlStruct11, UrlStruct urlStruct12, Integer num4, VideoControlStruct videoControlStruct, Long l, Integer num5, String str4, UrlStruct urlStruct13, Boolean bool2, UrlStruct urlStruct14, Double d, Map<String, UrlStruct> map, Boolean bool3, UrlStruct urlStruct15, List<BigThumb> list2, String str5, Boolean bool4, UrlStruct urlStruct16, Integer num6, FakeHorizontalStruct fakeHorizontalStruct, Double d2, String str6, UrlStruct urlStruct17, UrlStruct urlStruct18) {
        this.Id = str;
        this.Height = num;
        this.Width = num2;
        this.Duration = num3;
        this.Ratio = str2;
        this.HasWatermark = bool;
        this.Cover = urlStruct;
        this.OriginCover = urlStruct2;
        this.BitrateInfos = list;
        this.DynamicCover = urlStruct3;
        this.PlayAddrH264 = urlStruct4;
        this.PlayAddr = urlStruct5;
        this.DownloadAddr = urlStruct6;
        this.PlayAddrLowbr = urlStruct7;
        this.NewDownloadAddr = urlStruct8;
        this.DownloadSuffixLogoAddr = urlStruct9;
        this.PlayAddrH265 = urlStruct10;
        this.CodecType = str3;
        this.UIAlikeDownloadAddr = urlStruct11;
        this.CaptionDownloadAddr = urlStruct12;
        this.ContentType = num4;
        this.ControlInfo = videoControlStruct;
        this.CdnUrlExpired = l;
        this.IsLongVideo = num5;
        this.VideoModel = str4;
        this.AnimatedCover = urlStruct13;
        this.NeedSetToken = bool2;
        this.AiCover = urlStruct14;
        this.CoverTsp = d;
        this.MiscDownloadAddrs = map;
        this.IsCallBack = bool3;
        this.PlayAddrByteVC1 = urlStruct15;
        this.BigThumbs = list2;
        this.meta = str5;
        this.UseStaticCover = bool4;
        this.OptimizedCover = urlStruct16;
        this.HorizontalType = num6;
        this.FakeHorizontalInfo = fakeHorizontalStruct;
        this.TrailerStartTime = d2;
        this.MiscDownloadAddrsStr = str6;
        this.BlurCover = urlStruct17;
        this.ResetCover = urlStruct18;
    }
}
