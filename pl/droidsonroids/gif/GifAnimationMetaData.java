package pl.droidsonroids.gif;

import X.C2355271H1m;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Locale;
import pl.droidsonroids.gif.GifAnimationMetaData;

/* loaded from: classes48.dex */
public class GifAnimationMetaData implements Serializable, Parcelable {
    public static final Parcelable.Creator<GifAnimationMetaData> CREATOR = new Parcelable.Creator<GifAnimationMetaData>() { // from class: X.1H1m
        @Override // android.os.Parcelable.Creator
        public final GifAnimationMetaData[] newArray(int i) {
            return new GifAnimationMetaData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GifAnimationMetaData createFromParcel(Parcel parcel) {
            return new GifAnimationMetaData(parcel, (C2355271H1m) null);
        }
    };
    public static final long serialVersionUID = 5692363926580237325L;
    public final int mDuration;
    public final int mHeight;
    public final int mImageCount;
    public final int mLoopCount;
    public final long mMetadataBytesCount;
    public final long mPixelsBytesCount;
    public final int mWidth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAllocationByteCount() {
        return this.mPixelsBytesCount;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getLoopCount() {
        return this.mLoopCount;
    }

    public long getMetadataAllocationByteCount() {
        return this.mMetadataBytesCount;
    }

    public int getNumberOfFrames() {
        return this.mImageCount;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public GifAnimationMetaData(FileDescriptor fileDescriptor) {
        this(new GifInfoHandle(fileDescriptor));
    }

    public GifAnimationMetaData(ContentResolver contentResolver, Uri uri) throws IOException {
        GifInfoHandle gifInfoHandle;
        int i = GifInfoHandle.LIZIZ;
        if ("file".equals(uri.getScheme())) {
            gifInfoHandle = new GifInfoHandle(uri.getPath());
        } else {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                gifInfoHandle = new GifInfoHandle(assetFileDescriptorOpenAssetFileDescriptor);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not open AssetFileDescriptor for ");
                sb.append(uri);
                throw new IOException(StringBuilderCache.release(sb));
            }
        }
        this(gifInfoHandle);
    }

    public boolean isAnimated() {
        if (this.mImageCount > 1 && this.mDuration > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        String string;
        int i = this.mLoopCount;
        if (i == 0) {
            string = "Infinity";
        } else {
            string = Integer.toString(i);
        }
        String str = String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, loops: %s, duration: %d", Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), Integer.valueOf(this.mImageCount), string, Integer.valueOf(this.mDuration));
        if (isAnimated()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Animated ");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public GifAnimationMetaData(File file) {
        this(file.getPath());
    }

    public GifAnimationMetaData(GifInfoHandle gifInfoHandle) {
        this.mLoopCount = gifInfoHandle.LJI();
        this.mDuration = gifInfoHandle.LJ();
        this.mWidth = gifInfoHandle.LJIIJ();
        this.mHeight = gifInfoHandle.LJFF();
        this.mImageCount = gifInfoHandle.LJIIIZ();
        this.mMetadataBytesCount = gifInfoHandle.LJII();
        this.mPixelsBytesCount = gifInfoHandle.LIZ();
        gifInfoHandle.LJIILJJIL();
    }

    public GifAnimationMetaData(InputStream inputStream) {
        this(new GifInfoHandle(inputStream));
    }

    public GifAnimationMetaData(AssetFileDescriptor assetFileDescriptor) {
        this(new GifInfoHandle(assetFileDescriptor));
    }

    public GifAnimationMetaData(ByteBuffer byteBuffer) {
        this(new GifInfoHandle(byteBuffer));
    }

    public GifAnimationMetaData(String str) {
        this(new GifInfoHandle(str));
    }

    public GifAnimationMetaData(byte[] bArr) {
        this(new GifInfoHandle(bArr));
    }

    public GifAnimationMetaData(AssetManager assetManager, String str) {
        this(assetManager.openFd(str));
    }

    public GifAnimationMetaData(Resources resources, int i) {
        this(resources.openRawResourceFd(i));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mLoopCount);
        parcel.writeInt(this.mDuration);
        parcel.writeInt(this.mHeight);
        parcel.writeInt(this.mWidth);
        parcel.writeInt(this.mImageCount);
        parcel.writeLong(this.mMetadataBytesCount);
        parcel.writeLong(this.mPixelsBytesCount);
    }

    public GifAnimationMetaData(Parcel parcel, C2355271H1m c2355271H1m) {
        this.mLoopCount = parcel.readInt();
        this.mDuration = parcel.readInt();
        this.mHeight = parcel.readInt();
        this.mWidth = parcel.readInt();
        this.mImageCount = parcel.readInt();
        this.mMetadataBytesCount = parcel.readLong();
        this.mPixelsBytesCount = parcel.readLong();
    }

    public long getDrawableAllocationByteCount(GifDrawable gifDrawable, int i) {
        int allocationByteCount;
        if (i >= 1 && i <= 65535) {
            int i2 = i * i;
            if (gifDrawable != null && !gifDrawable.f.isRecycled()) {
                allocationByteCount = gifDrawable.f.getAllocationByteCount();
            } else {
                allocationByteCount = ((this.mWidth * this.mHeight) * 4) / i2;
            }
            return (this.mPixelsBytesCount / i2) + allocationByteCount;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sample size ");
        sb.append(i);
        sb.append(" out of range <1, ");
        sb.append((char) 65535);
        sb.append(">");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
