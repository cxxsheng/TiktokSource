package com.bytedance.ies.nleimage.jni;

/* loaded from: classes49.dex */
public final class Config {
    public transient long LIZ;
    public transient boolean LIZIZ;

    public static class Experiment {
        public transient long LIZ;
        public transient boolean LIZIZ;

        public Experiment() {
            long jNew_Config_Experiment = NLEImageSwigJNI.new_Config_Experiment();
            this.LIZIZ = true;
            this.LIZ = jNew_Config_Experiment;
        }

        public final void finalize() {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        NLEImageSwigJNI.delete_Config_Experiment(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }
    }

    public static class Graffiti {
        public transient long LIZ;
        public transient boolean LIZIZ;

        public Graffiti() {
            long jNew_Config_Graffiti = NLEImageSwigJNI.new_Config_Graffiti();
            this.LIZIZ = true;
            this.LIZ = jNew_Config_Graffiti;
        }

        public final void finalize() {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        NLEImageSwigJNI.delete_Config_Graffiti(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }
    }

    public static class Image {
        public transient long LIZ;
        public transient boolean LIZIZ;

        public Image() {
            long jNew_Config_Image = NLEImageSwigJNI.new_Config_Image();
            this.LIZIZ = true;
            this.LIZ = jNew_Config_Image;
        }

        public final void finalize() {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        NLEImageSwigJNI.delete_Config_Image(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }
    }

    public static class ImageMatting {
        public transient long LIZ;
        public transient boolean LIZIZ;

        public ImageMatting() {
            long jNew_Config_ImageMatting = NLEImageSwigJNI.new_Config_ImageMatting();
            this.LIZIZ = true;
            this.LIZ = jNew_Config_ImageMatting;
        }

        public final void finalize() {
            synchronized (this) {
                long j = this.LIZ;
                if (j != 0) {
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        NLEImageSwigJNI.delete_Config_ImageMatting(j);
                    }
                    this.LIZ = 0L;
                }
            }
        }
    }

    public Config() {
        long jNew_Config = NLEImageSwigJNI.new_Config();
        this.LIZIZ = true;
        this.LIZ = jNew_Config;
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.LIZ;
            if (j != 0) {
                if (this.LIZIZ) {
                    this.LIZIZ = false;
                    NLEImageSwigJNI.delete_Config(j);
                }
                this.LIZ = 0L;
            }
        }
    }
}
