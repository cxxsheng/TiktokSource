package com.ss.android.ugc.aweme.live.alphaplayer.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes48.dex */
public class DataSource {
    public boolean autoRelease = true;
    public String errorInfo;
    public boolean isValid;
    public DataInfo landscapeDataInfo;
    public boolean loop;
    public long messageId;
    public DataInfo portraitDataInfo;

    /* loaded from: classes47.dex */
    public static final class Layer {
        public Area alphaArea;
        public boolean enableTap;
        public MaskContainer maskContainer;
        public String name;
        public Area rgbArea;
        public int type;
    }

    public static final class MaskContainer {
        public int alignType;
        public Area alphaArea;
        public int[] anchorPoint;
        public int containerType;
        public Paddings contentPadding;
        public boolean disableFlexX;
        public boolean disableFlexY;
        public String fallbackLayer;
        public Paddings flexPadding;
        public Area rgbArea;
    }

    public static abstract class Renderable {
    }

    public static final class Area {
        public float bottom;
        public float left;
        public float right;
        public float top;

        public Area() {
        }

        public final float height() {
            return this.bottom - this.top;
        }

        public final float width() {
            return this.right - this.left;
        }

        public void flipX() {
            this.left = -this.left;
            this.right = -this.right;
        }

        public void flipY() {
            this.top = -this.top;
            this.bottom = -this.bottom;
        }

        public boolean isValid() {
            if (this.left <= this.right && this.top <= this.bottom) {
                return true;
            }
            return false;
        }

        public void scale(float f) {
            scaleX(f);
            scaleY(f);
        }

        public Area(int[] iArr) {
            this(iArr[0], iArr[1], r1 + iArr[2], r3 + iArr[3]);
        }

        public static Area copy(Area area) {
            if (area == null) {
                return null;
            }
            Area area2 = new Area();
            area2.left = area.left;
            area2.top = area.top;
            area2.right = area.right;
            area2.bottom = area.bottom;
            return area2;
        }

        public Area reset(int[] iArr) {
            this.left = iArr[0];
            this.top = iArr[1];
            this.right = r2 + iArr[2];
            this.bottom = r1 + iArr[3];
            return this;
        }

        public void scaleX(float f) {
            if (f != 1.0f) {
                this.left *= f;
                this.right *= f;
            }
        }

        public void scaleY(float f) {
            if (f != 1.0f) {
                this.top *= f;
                this.bottom *= f;
            }
        }

        public void offset(float f, float f2) {
            this.left += f;
            this.top += f2;
            this.right += f;
            this.bottom += f2;
        }

        public Area normalize(float f, float f2) {
            if (f == 0.0f || f2 == 0.0f) {
                return this;
            }
            normalize(this.left, this.top, this.right, this.bottom, f, f2);
            return this;
        }

        public Area normalize(int[] iArr, float f, float f2) {
            if (f == 0.0f || f2 == 0.0f || iArr == null || iArr.length != 4) {
                return this;
            }
            normalize(iArr[0], iArr[1], r2 + iArr[2], r1 + iArr[3], f, f2);
            return this;
        }

        public Area(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }

        public Area normalize(float f, float f2, float f3, float f4, float f5, float f6) {
            if (f5 != 0.0f && f6 != 0.0f) {
                this.left = f / f5;
                this.top = f2 / f6;
                this.right = f3 / f5;
                this.bottom = f4 / f6;
            }
            return this;
        }
    }

    public static class DataInfo {
        public int actualHeight;
        public int actualWidth;
        public Area alphaArea;
        public List<Layer> layers;
        public Map<String, Map<String, Element>> masks;
        public String path;
        public Area rgbArea;
        public ScaleType scaleType = ScaleType.ScaleAspectFill;
        public int totalFrame;
        public int version;
        public int videoHeight;
        public int videoWidth;

        public int getActualHeight() {
            return this.actualHeight;
        }

        public int getActualWidth() {
            return this.actualWidth;
        }

        public Area getAlphaArea() {
            return this.alphaArea;
        }

        public List<Layer> getLayers() {
            return this.layers;
        }

        public Map<String, Map<String, Element>> getMasks() {
            return this.masks;
        }

        public String getPath() {
            return this.path;
        }

        public Area getRgbArea() {
            return this.rgbArea;
        }

        public ScaleType getScaleType() {
            return this.scaleType;
        }

        public int getTotalFrame() {
            return this.totalFrame;
        }

        public int getVersion() {
            return this.version;
        }

        public int getVideoHeight() {
            return this.videoHeight;
        }

        public int getVideoWidth() {
            return this.videoWidth;
        }

        public DataInfo() {
        }

        public boolean isSupportZip() {
            if (this.version >= 1 && this.rgbArea != null && this.alphaArea != null) {
                return true;
            }
            return false;
        }

        public boolean isSupportLayers() {
            List<Layer> list;
            if (this.version >= 2 && (list = this.layers) != null && !list.isEmpty()) {
                return true;
            }
            return false;
        }

        public boolean isSupportMask() {
            Map<String, Map<String, Element>> map;
            if (this.version >= 1 && (map = this.masks) != null && !map.isEmpty()) {
                return true;
            }
            return false;
        }

        public DataInfo setActualHeight(int i) {
            this.actualHeight = i;
            return this;
        }

        public DataInfo setActualWidth(int i) {
            this.actualWidth = i;
            return this;
        }

        public DataInfo setLayers(List<Layer> list) {
            this.layers = list;
            return this;
        }

        public DataInfo setMasks(Map<String, Map<String, Element>> map) {
            this.masks = map;
            return this;
        }

        public DataInfo setScaleType(ScaleType scaleType) {
            this.scaleType = scaleType;
            return this;
        }

        public DataInfo setTotalFrame(int i) {
            this.totalFrame = i;
            return this;
        }

        public DataInfo setVersion(int i) {
            this.version = i;
            return this;
        }

        public DataInfo setVideoHeight(int i) {
            this.videoHeight = i;
            return this;
        }

        public DataInfo setVideoWidth(int i) {
            this.videoWidth = i;
            return this;
        }

        public DataInfo setScaleType(int i) {
            this.scaleType = ScaleType.convertFrom(i);
            return this;
        }

        public DataInfo(String str) {
            this.path = str;
        }

        public DataInfo setAlphaArea(int[] iArr) {
            if (iArr != null && iArr.length == 4) {
                this.alphaArea = new Area(iArr);
            }
            return this;
        }

        public DataInfo setRgbArea(int[] iArr) {
            if (iArr != null && iArr.length == 4) {
                this.rgbArea = new Area(iArr);
            }
            return this;
        }

        public static DataInfo copy(DataInfo dataInfo) {
            if (dataInfo == null) {
                return null;
            }
            DataInfo dataInfo2 = new DataInfo();
            dataInfo2.path = dataInfo.path;
            dataInfo2.scaleType = dataInfo.scaleType;
            dataInfo2.totalFrame = dataInfo.totalFrame;
            dataInfo2.alphaArea = Area.copy(dataInfo.alphaArea);
            dataInfo2.rgbArea = Area.copy(dataInfo.rgbArea);
            dataInfo2.videoWidth = dataInfo.videoWidth;
            dataInfo2.videoHeight = dataInfo.videoHeight;
            dataInfo2.actualWidth = dataInfo.actualWidth;
            dataInfo2.actualHeight = dataInfo.actualHeight;
            dataInfo2.version = dataInfo.version;
            dataInfo2.masks = dataInfo.masks;
            dataInfo2.layers = dataInfo.layers;
            return dataInfo2;
        }
    }

    public boolean getAutoRelease() {
        return this.autoRelease;
    }

    public String getErrorInfo() {
        return this.errorInfo;
    }

    public boolean getLoop() {
        return this.loop;
    }

    public long getMessageId() {
        return this.messageId;
    }

    public boolean isValid() {
        return this.isValid;
    }

    private void checkValid() {
        this.isValid = checkValid(this.portraitDataInfo);
    }

    public static final class Element extends Renderable {
        public int fitType;
        public int[] renderFrame;
        public int[] sourceFrame;
        public int type;

        public boolean isValid() {
            int[] iArr;
            int[] iArr2;
            int i = this.type;
            if (i != 0 && i != 1) {
                return false;
            }
            int i2 = this.fitType;
            if ((i2 == 0 || i2 == 1) && (iArr = this.sourceFrame) != null && iArr.length == 4 && (iArr2 = this.renderFrame) != null && iArr2.length == 4) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Element{type=");
            sb.append(this.type);
            sb.append(", fitType=");
            sb.append(this.fitType);
            sb.append(", sourceFrame=");
            sb.append(Arrays.toString(this.sourceFrame));
            sb.append(", renderFrame=");
            sb.append(Arrays.toString(this.renderFrame));
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public DataSource setAutoRelease(boolean z) {
        this.autoRelease = z;
        return this;
    }

    public DataSource setLoop(boolean z) {
        this.loop = z;
        return this;
    }

    public DataSource setMessageId(long j) {
        this.messageId = j;
        return this;
    }

    public DataSource setLandscapeDataInfo(DataInfo dataInfo) {
        this.landscapeDataInfo = dataInfo;
        checkValid();
        return this;
    }

    public DataSource setPortraitDataInfo(DataInfo dataInfo) {
        this.portraitDataInfo = dataInfo;
        checkValid();
        return this;
    }

    public DataInfo getDataInfo(int i) {
        if (1 == i) {
            return this.portraitDataInfo;
        }
        return this.landscapeDataInfo;
    }

    public static DataSource copy(DataSource dataSource) {
        if (dataSource == null) {
            return null;
        }
        DataSource dataSource2 = new DataSource();
        dataSource2.setPortraitDataInfo(DataInfo.copy(dataSource.portraitDataInfo));
        dataSource2.setLandscapeDataInfo(DataInfo.copy(dataSource.landscapeDataInfo));
        dataSource2.setLoop(dataSource.loop);
        dataSource2.setAutoRelease(dataSource.autoRelease);
        dataSource2.setMessageId(dataSource.messageId);
        dataSource2.isValid = dataSource.isValid;
        dataSource2.errorInfo = dataSource.errorInfo;
        return dataSource2;
    }

    public enum ScaleType {
        ScaleToFill(0),
        ScaleAspectFitCenter(1),
        ScaleAspectFill(2),
        TopFill(3),
        BottomFill(4),
        LeftFill(5),
        RightFill(6),
        TopFit(7),
        BottomFit(8),
        LeftFit(9),
        RightFit(10);

        public int index;

        public static ScaleType convertFrom(int i) {
            switch (i) {
                case 0:
                    return ScaleToFill;
                case 1:
                    return ScaleAspectFitCenter;
                case 2:
                    return ScaleAspectFill;
                case 3:
                    return TopFill;
                case 4:
                    return BottomFill;
                case 5:
                    return LeftFill;
                case 6:
                    return RightFill;
                case 7:
                    return TopFit;
                case 8:
                    return BottomFit;
                case 9:
                    return LeftFit;
                case 10:
                    return RightFit;
                default:
                    return ScaleAspectFill;
            }
        }

        ScaleType(int i) {
            this.index = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if ((kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r5, "https://", false, 2, null) | kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r5, "http://", false, 2, null)) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean checkValid(com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.DataInfo r7) {
        /*
            r6 = this;
            r2 = 0
            if (r7 != 0) goto L8
            java.lang.String r0 = "dataInfo is null."
            r6.errorInfo = r0
            return r2
        L8:
            java.lang.String r0 = r7.path
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L15
            java.lang.String r0 = "dataPath is empty."
            r6.errorInfo = r0
            return r2
        L15:
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r7.path
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L4c
            java.lang.String r5 = r7.path
            if (r5 == 0) goto L37
            java.lang.String r0 = "http://"
            r4 = 2
            r3 = 0
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r5, r0, r2, r4, r3)
            java.lang.String r0 = "https://"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r0, r2, r4, r3)
            r0 = r0 | r1
            if (r0 != 0) goto L4c
        L37:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dataPath is not exist, path: "
            r1.append(r0)
            java.lang.String r0 = r7.path
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.errorInfo = r0
            return r2
        L4c:
            int r0 = r7.version
            if (r0 <= 0) goto La9
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$Area r1 = r7.alphaArea
            if (r1 == 0) goto La4
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$Area r0 = r7.rgbArea
            if (r0 == 0) goto La4
            boolean r0 = r1.isValid()
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$Area r0 = r7.rgbArea
            boolean r0 = r0.isValid()
            if (r0 == 0) goto L9f
            int r0 = r7.videoWidth
            if (r0 <= 0) goto L9a
            int r0 = r7.videoHeight
            if (r0 <= 0) goto L9a
            int r0 = r7.actualWidth
            if (r0 <= 0) goto L95
            int r0 = r7.actualHeight
            if (r0 <= 0) goto L95
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$Area r0 = r7.rgbArea
            float r1 = r0.width()
            int r0 = r7.actualWidth
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L90
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$Area r0 = r7.rgbArea
            float r1 = r0.height()
            int r0 = r7.actualHeight
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto La9
        L90:
            java.lang.String r0 = "rgb area is not equal to actual size"
            r6.errorInfo = r0
            return r2
        L95:
            java.lang.String r0 = "actual size is wrong"
            r6.errorInfo = r0
            return r2
        L9a:
            java.lang.String r0 = "video size is wrong"
            r6.errorInfo = r0
            return r2
        L9f:
            java.lang.String r0 = "area is invalid"
            r6.errorInfo = r0
            return r2
        La4:
            java.lang.String r0 = "area is empty"
            r6.errorInfo = r0
            return r2
        La9:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.checkValid(com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$DataInfo):boolean");
    }
}
